package jp.co.kiramex.dbSample.util;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DatebaseManager {

	//データベース接続と結果取得のための変数

	private static Connection con;

	/*
	 * データベース接続を行うメソッド
	 */
	public static Connection getConnection() throws SQLException, ClassNotFoundException{

		// 1ドライバのクラスをjava上で読み込む
		Class.forName("com.mysql.cj.jdbc.Driver");

		//2DBと接続する

		con = DriverManager.getConnection(
				"jdbc:mysql://localhost/world?useSSL=false&allowPublicKeyRetrieval=true",
				"root",
				"gsx400skatana"
				);


		return con;

	}

	/*
	 * データベースを閉じるメソッド
	 */

	public static void close() {

		if (con != null) {
			try {
				con.close();
			} catch (SQLException e) {

				e.printStackTrace();
			}
		}

	}

}
