<%@page contentType="text/html; charset=UTF-8" %>
<%@ page import="java.util.List" %>
<%@ page import="bean.Item" %>

<%@include file="../header.html" %>
<%@include file="menu.jsp" %>

<%
List<Item> cart = (List<Item>) request.getAttribute("cart");
String name = (String) request.getAttribute("name");
String address = (String) request.getAttribute("address");
int count = 1;
%>
<p>商品購入一覧</p>
<% if (cart != null) {
    for (Item p : cart) {
%>
    <div style="display:flex; align-items:center; margin-bottom:15px;">
    
    	<div style="width:60px;">
        商品<%= count %>
    	</div>

    	<div style="margin-right:15px;">
        <img src="image/<%= p.getProduct().getId() %>.jpg" width="120">
    	</div>

    	<div style="width:120px;">
        <%= p.getProduct().getName() %>
    	</div>

    	<div style="width:80px;">
        <%= p.getProduct().getPrice() %>円
    	</div>

    	<div style="width:50px;">
        <%= p.getCount() %>個
    	</div>

	</div>
<%
        count++;
    }
}
%>

<p>
<%= name %>さん、購入手続きが完了しました。<br>
<%= address %>にお届けします
</p>

<%@include file="../footer.html" %>