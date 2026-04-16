package chapter3;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

// 以下のアノテーションでURLに対応するサーブレットを起動する
@WebServlet(urlPatterns={"/chapter3/hello"})
// HttpServlet を継承させる
public class Hello extends HttpServlet {
	// 親クラスであるHttpServletがもつdoGet()メソッドをオーバーロード
	public void doGet (
		HttpServletRequest request, HttpServletResponse response
	) throws ServletException, IOException {
		PrintWriter out=response.getWriter();
		out.println("Hello Servlet22222!");
		out.println(new java.util.Date());
	}
}