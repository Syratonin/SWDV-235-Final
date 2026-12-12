package gg.jte.generated.ondemand;
@SuppressWarnings("unchecked")
public final class JteordersGenerated {
	public static final String JTE_NAME = "orders.jte";
	public static final int[] JTE_LINE_INFO = {0,0,0,0,0,10,10,10,10,16,16,20,20,22,22,26,26,26,30,30,30,34,34,34,37,37,37,37,45,45,47,47,59,59,59,0,1,1,1,1};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, edu.cwi.data.User user, java.util.List<edu.cwi.data.Order> orders) {
		jteOutput.writeContent("\r\n<!DOCTYPE html>\r\n<html>\r\n<head>\r\n    <title>My Orders</title>\r\n</head>\r\n<body>\r\n\r\n    <h1>Welcome, ");
		jteOutput.setContext("h1", null);
		jteOutput.writeUserContent(user.getFirstName());
		jteOutput.writeContent("!</h1>\r\n\r\n    <h2>Current Orders</h2>\r\n\r\n    <hr>\r\n\r\n    ");
		if (orders.isEmpty()) {
			jteOutput.writeContent("\r\n\r\n        <p>You haven't placed any orders yet.</p>\r\n\r\n    ");
		} else {
			jteOutput.writeContent("\r\n\r\n        ");
			for (var order : orders) {
				jteOutput.writeContent("\r\n\r\n            <div>\r\n\r\n                <h3>Order #");
				jteOutput.setContext("h3", null);
				jteOutput.writeUserContent(order.getId());
				jteOutput.writeContent("</h3>\r\n\r\n                <p>\r\n                    Date:\r\n                    ");
				jteOutput.setContext("p", null);
				jteOutput.writeUserContent(order.getOrderDate() == null ? "Not available" : order.getOrderDate().toString());
				jteOutput.writeContent("\r\n                </p>\r\n\r\n                <p>\r\n                    Total: $");
				jteOutput.setContext("p", null);
				jteOutput.writeUserContent(order.getTotalAmount());
				jteOutput.writeContent("\r\n                </p>\r\n\r\n                <a href=\"/orders/");
				jteOutput.setContext("a", "href");
				jteOutput.writeUserContent(order.getId());
				jteOutput.setContext("a", null);
				jteOutput.writeContent("\">\r\n                    View Order Details\r\n                </a>\r\n\r\n            </div>\r\n\r\n            <hr>\r\n\r\n        ");
			}
			jteOutput.writeContent("\r\n\r\n    ");
		}
		jteOutput.writeContent("\r\n\r\n\r\n    <h2>Create a New Order</h2>\r\n\r\n    <form action=\"/orders\" method=\"POST\">\r\n\r\n        <button type=\"submit\">Create New Order</button>\r\n\r\n    </form>\r\n\r\n</body>\r\n</html>");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		edu.cwi.data.User user = (edu.cwi.data.User)params.get("user");
		java.util.List<edu.cwi.data.Order> orders = (java.util.List<edu.cwi.data.Order>)params.get("orders");
		render(jteOutput, jteHtmlInterceptor, user, orders);
	}
}
