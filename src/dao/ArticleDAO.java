package dao;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;

import model.Article;

public class ArticleDAO extends ConnectionDAO {
    	/**
	 * Constructor
	 * 
	 */
	public ArticleDAO() {
		super();
	}

	/**
	 * Permet d'ajouter un article dans la table article.
	 * Le mode est auto-commit par defaut : chaque insertion est validee
	 * 
	 * @param article l'artucle a ajouter
	 * @return retourne le nombre de lignes ajoutees dans la table
	 */
	public int add(Article article) {
		Connection con = null;
		PreparedStatement ps = null;
		int returnValue = 0;

		// connexion a la base de donnees
		try {

			// tentative de connexion
			con = DriverManager.getConnection(URL, LOGIN, PASS);
			// preparation de l'instruction SQL, chaque ? represente une valeur
			// a communiquer dans l'insertion.
			// les getters permettent de recuperer les valeurs des attributs souhaites
			ps = con.prepareStatement(
				"INSERT INTO article(reference, designation, upet, qtyStock, idSupplier) VALUES(?, ?, ?, ?, ?)"
			);

			ps.setString(1, article.getReference());
			ps.setString(2, article.getDesignation());
			ps.setInt(3, article.getUpet());
			ps.setInt(4, article.getQtystock());
			ps.setInt(5, article.getSupplierId());

            // Execution de la requete
			returnValue = ps.executeUpdate();

		} catch (Exception e) {
			if (e.getMessage().contains("ORA-00001"))
				System.out.println("Cet identifiant d'article existe déjà. Ajout impossible !");
			else
				e.printStackTrace();
		} finally {
			// fermeture du preparedStatement et de la connexion
			try {
				if (ps != null) {
					ps.close();
				}
			} catch (Exception ignore) {
			}
			try {
				if (con != null) {
					con.close();
				}
			} catch (Exception ignore) {
			}
		}
		return returnValue;
	}

	/**
	 * Permet de modifier un article dans la table article.
	 * Le mode est auto-commit par defaut : chaque modification est validee
	 * 
	 * @param article l'artucle a modifier
	 * @return retourne le nombre de lignes modifiees dans la table
	 */
	public int update(Article article) {
		Connection con = null;
		PreparedStatement ps = null;
		int returnValue = 0;

		// connexion a la base de donnees
		try {

			// tentative de connexion
			con = DriverManager.getConnection(URL, LOGIN, PASS);
			// preparation de l'instruction SQL, chaque ? represente une valeur
			// a communiquer dans la modification.
			// les getters permettent de recuperer les valeurs des attributs souhaites
			ps = con.prepareStatement("UPDATE article set designation = ?, upet = ?, qtystock = ? WHERE reference = ?");
			ps.setString(1, article.getDesignation());
			ps.setInt(2, article.getUpet());
			ps.setInt(3, article.getQtystock());
			ps.setString(4, article.getReference());

			// Execution de la requete
			returnValue = ps.executeUpdate();

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			// fermeture du preparedStatement et de la connexion
			try {
				if (ps != null) {
					ps.close();
				}
			} catch (Exception ignore) {
			}
			try {
				if (con != null) {
					con.close();
				}
			} catch (Exception ignore) {
			}
		}
		return returnValue;
	}

	/**
	 * Permet de supprimer un article par reference dans la table article.
	 * Le mode est auto-commit par defaut : chaque suppression est validee
	 * 
	 * @param reference la reference de l'article à supprimer
	 * @return retourne le nombre de lignes supprimees dans la table
	 */
	public int delete(String reference) {
		Connection con = null;
		PreparedStatement ps = null;
		int returnValue = 0;

		// connexion a la base de donnees
		try {

			// tentative de connexion
			con = DriverManager.getConnection(URL, LOGIN, PASS);
			// preparation de l'instruction SQL, le ? represente la valeur de la référence
			// a communiquer dans la suppression.
			// le getter permet de recuperer la valeur de la référence de l'article
			ps = con.prepareStatement("DELETE FROM article WHERE reference = ?");
			ps.setString(1, reference);

			// Execution de la requete
			returnValue = ps.executeUpdate();

		} catch (Exception e) {
            e.printStackTrace();
		} finally {
			// fermeture du preparedStatement et de la connexion
			try {
				if (ps != null) {
					ps.close();
				}
			} catch (Exception ignore) {
			}
			try {
				if (con != null) {
					con.close();
				}
			} catch (Exception ignore) {
			}
		}
		return returnValue;
	}


	/**
	 * Permet de recuperer un article a partir de sa reference
	 * 
	 * @param reference la reference de l'article a recuperer
	 * @return l'article trouve;
	 * 			null si aucun article ne correspond a cette reference
	 */
	public Article get(String reference) {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		Article returnValue = null;

		// connexion a la base de donnees
		try {

			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("SELECT * FROM article INNER JOIN supplier ON (idSupplier = id) WHERE reference = ?");
			ps.setString(1, reference);

			// on execute la requete
			// rs contient un pointeur situe juste avant la premiere ligne retournee
			rs = ps.executeQuery();
			// passe a la premiere (et unique) ligne retournee
			if (rs.next()) {
				returnValue = new Article(rs.getString("reference"),
									      rs.getString("designation"),
									      rs.getInt("upet"),
									      rs.getInt("qtystock"),
									      rs.getInt("idSupplier"),
                                          rs.getString("name"));
			}
		} catch (Exception ee) {
			ee.printStackTrace();
		} finally {
			// fermeture du ResultSet, du PreparedStatement et de la Connexion
			try {
				if (rs != null) {
					rs.close();
				}
			} catch (Exception ignore) {
			}
			try {
				if (ps != null) {
					ps.close();
				}
			} catch (Exception ignore) {
			}
			try {
				if (con != null) {
					con.close();
				}
			} catch (Exception ignore) {
			}
		}
		return returnValue;
	}

	/**
	 * Permet de recuperer tous les fournisseurs stockes dans la table fournisseur
	 * 
	 * @return une ArrayList de fournisseur
	 */
	public ArrayList<Article> getList() {
		Connection con = null;
		PreparedStatement ps = null;
		ResultSet rs = null;
		ArrayList<Article> returnValue = new ArrayList<Article>();

		// connexion a la base de donnees
		try {
			con = DriverManager.getConnection(URL, LOGIN, PASS);
			ps = con.prepareStatement("SELECT * FROM article INNER JOIN supplier ON (idSupplier = id) ORDER BY reference");

			// on execute la requete
			rs = ps.executeQuery();
			// on parcourt les lignes du resultat
			while (rs.next()) {
				returnValue.add(new Article(rs.getString("reference"),
						      rs.getString("designation"),
						      rs.getInt("upet"),
						      rs.getInt("qtystock"),
						      rs.getInt("idSupplier"),
                              rs.getString("name")));
			}
		} catch (Exception ee) {
			ee.printStackTrace();
		} finally {
			// fermeture du rs, du preparedStatement et de la connexion
			try {
				if (rs != null)
					rs.close();
			} catch (Exception ignore) {
			}
			try {
				if (ps != null)
					ps.close();
			} catch (Exception ignore) {
			}
			try {
				if (con != null)
					con.close();
			} catch (Exception ignore) {
			}
		}
		return returnValue;
	}

	
	/**
	 * ATTENTION : Cette méthode n'a pas vocation à être executée lors d'une utilisation normale du programme !
	 * Elle existe uniquement pour TESTER les méthodes écrites au-dessus !
	 * 
	 * @param args non utilisés
	 * @throws SQLException si une erreur se produit lors de la communication avec la BDD
	 */
	// public static void main(String[] args) throws SQLException {
	// 	int returnValue;
	// 	SupplierDAO supplierDAO = new SupplierDAO();
	// 	// Ce test va utiliser directement votre BDD, on essaie d'éviter les collisions avec vos données en prenant de grands ID
	// 	int[] ids = {424242, 424243, 424244};
	// 	// test du constructeur
	// 	Supplier s1 = new Supplier(ids[0], "Mon fournisseur principal", "Rouen", "monfournisseurprincipal@mail.com");
	// 	Supplier s2 = new Supplier(ids[1], "Mon fournisseur secondaire", "Le Havre", "monfournisseursecondaire@mail.com");
	// 	Supplier s3 = new Supplier(ids[2], "Mon fournisseur de secours", "Paris", "monfournisseursecours@mail.com");
	// 	// test de la methode add
	// 	returnValue = supplierDAO.add(s1);
	// 	System.out.println(returnValue + " fournisseur ajoute");
	// 	returnValue = supplierDAO.add(s2);
	// 	System.out.println(returnValue + " fournisseur ajoute");
	// 	returnValue = supplierDAO.add(s3);
	// 	System.out.println(returnValue + " fournisseur ajoute");
	// 	System.out.println();
		
	// 	// test de la methode get
	// 	Supplier sg = supplierDAO.get(1);
	// 	// appel implicite de la methode toString de la classe Object (a eviter)
	// 	System.out.println(sg);
	// 	System.out.println();
		
	// 	// test de la methode getList
	// 	ArrayList<Supplier> list = supplierDAO.getList();
	// 	for (Supplier s : list) {
	// 		// appel explicite de la methode toString de la classe Object (a privilegier)
	// 		System.out.println(s.toString());
	// 	}
	// 	System.out.println();
	// 	// test de la methode delete
	// 	// On supprime les 3 articles qu'on a créé
	// 	returnValue = 0;
	// 	for (int id : ids) {
	// 		returnValue = supplierDAO.delete(id);
	// 		System.out.println(returnValue + " fournisseur supprime");
	// 	}
		
	// 	System.out.println();
	// }
}
