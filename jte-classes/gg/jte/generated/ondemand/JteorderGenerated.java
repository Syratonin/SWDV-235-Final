package gg.jte.generated.ondemand;
@SuppressWarnings("unchecked")
public final class JteorderGenerated {
	public static final String JTE_NAME = "order.jte";
	public static final int[] JTE_LINE_INFO = {0,0,0,0,0,11,11,11,11,13,13,13,16,16,16,19,19,19,25,25,27,27,28,28,31,31,31,33,33,33,35,35,35,37,37,37,39,39,39,43,43,43,43,50,50,51,51,56,56,56,56,108,108,108,131,131,131,0,1,2,2,2,2};
	public static void render(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, edu.cwi.data.User user, edu.cwi.data.Order order, java.util.List<edu.cwi.data.OrderItem> items) {
		jteOutput.writeContent("\r\n<!DOCTYPE html>\r\n<html>\r\n<head>\r\n    <title>Order Details</title>\r\n</head>\r\n<body>\r\n\r\n    <h1>Order #");
		jteOutput.setContext("h1", null);
		jteOutput.writeUserContent(order.getId());
		jteOutput.writeContent("</h1>\r\n\r\n    <h2>Welcome, ");
		jteOutput.setContext("h2", null);
		jteOutput.writeUserContent(user.getFirstName());
		jteOutput.writeContent("!</h2>\r\n\r\n    <p>Order Date:\r\n        ");
		jteOutput.setContext("p", null);
		jteOutput.writeUserContent(order.getOrderDate() == null ? "Not available" : order.getOrderDate().toString());
		jteOutput.writeContent("\r\n    </p>\r\n\r\n    <p>Total: $");
		jteOutput.setContext("p", null);
		jteOutput.writeUserContent(order.getTotalAmount());
		jteOutput.writeContent("</p>\r\n\r\n    <hr>\r\n\r\n    <h2>Order Items</h2>\r\n\r\n    ");
		if (items.isEmpty()) {
			jteOutput.writeContent("\r\n        <p>This order does not have any items yet.</p>\r\n    ");
		} else {
			jteOutput.writeContent("\r\n        ");
			for (var item : items) {
				jteOutput.writeContent("\r\n\r\n            <div>\r\n                <h3>");
				jteOutput.setContext("h3", null);
				jteOutput.writeUserContent(item.getItemName());
				jteOutput.writeContent("</h3>\r\n\r\n                <p>Description: ");
				jteOutput.setContext("p", null);
				jteOutput.writeUserContent(item.getItemDescription());
				jteOutput.writeContent("</p>\r\n\r\n                <p>Price: $");
				jteOutput.setContext("p", null);
				jteOutput.writeUserContent(item.getItemPrice());
				jteOutput.writeContent("</p>\r\n\r\n                <p>Quantity: ");
				jteOutput.setContext("p", null);
				jteOutput.writeUserContent(item.getQuantity());
				jteOutput.writeContent("</p>\r\n\r\n                <p>Item Total: $");
				jteOutput.setContext("p", null);
				jteOutput.writeUserContent(item.getTotal());
				jteOutput.writeContent("</p>\r\n\r\n                <button\r\n                    type=\"button\"\r\n                    onclick=\"deleteItem(");
				jteOutput.setContext("button", "onclick");
				jteOutput.writeUserContent(item.getId());
				jteOutput.setContext("button", null);
				jteOutput.writeContent(")\">\r\n                    Delete Item\r\n                </button>\r\n            </div>\r\n\r\n            <hr>\r\n\r\n        ");
			}
			jteOutput.writeContent("\r\n    ");
		}
		jteOutput.writeContent("\r\n\r\n\r\n    <h2>Add an Item</h2>\r\n\r\n    <form action=\"/orders/");
		jteOutput.setContext("form", "action");
		jteOutput.writeUserContent(order.getId());
		jteOutput.setContext("form", null);
		jteOutput.writeContent("/items\" method=\"POST\">\r\n\r\n        <div>\r\n            <label for=\"itemName\">Item Name:</label>\r\n            <input type=\"text\" id=\"itemName\"\r\n                   name=\"itemName\" required>\r\n        </div>\r\n\r\n        <br>\r\n\r\n        <div>\r\n            <label for=\"itemDescription\">Description:</label>\r\n            <input type=\"text\" id=\"itemDescription\"\r\n                   name=\"itemDescription\">\r\n        </div>\r\n\r\n        <br>\r\n\r\n        <div>\r\n            <label for=\"itemPrice\">Price:</label>\r\n            <input type=\"number\" id=\"itemPrice\"\r\n                   name=\"itemPrice\" step=\"0.01\"\r\n                   min=\"0.01\" required>\r\n        </div>\r\n\r\n        <br>\r\n\r\n        <div>\r\n            <label for=\"quantity\">Quantity:</label>\r\n            <input type=\"number\" id=\"quantity\"\r\n                   name=\"quantity\" min=\"1\" required>\r\n        </div>\r\n\r\n        <br>\r\n\r\n        <button type=\"submit\">Add Item</button>\r\n\r\n    </form>\r\n\r\n    <br>\r\n\r\n    <a href=\"/orders\">Back to My Orders</a>\r\n\r\n    <form action=\"/logout\" method=\"POST\">\r\n        <button type=\"submit\">Logout</button>\r\n    </form>\r\n\r\n\r\n    <script>\r\n\r\n        async function deleteItem(itemId) {\r\n\r\n            const orderId = \"");
		jteOutput.setContext("script", null);
		jteOutput.writeUserContent(order.getId());
		jteOutput.writeContent("\";\r\n\r\n            const response = await fetch(\r\n                \"/orders/\" + orderId + \"/items/\" + itemId,\r\n                {\r\n                    method: \"DELETE\"\r\n                }\r\n            );\r\n\r\n            if (response.redirected) {\r\n                window.location.href = response.url;\r\n            }\r\n            else if (response.ok) {\r\n                window.location.reload();\r\n            }\r\n            else {\r\n                alert(\"Unable to delete item.\");\r\n            }\r\n        }\r\n\r\n    </script>\r\n\r\n</body>\r\n</html>");
	}
	public static void renderMap(gg.jte.html.HtmlTemplateOutput jteOutput, gg.jte.html.HtmlInterceptor jteHtmlInterceptor, java.util.Map<String, Object> params) {
		edu.cwi.data.User user = (edu.cwi.data.User)params.get("user");
		edu.cwi.data.Order order = (edu.cwi.data.Order)params.get("order");
		java.util.List<edu.cwi.data.OrderItem> items = (java.util.List<edu.cwi.data.OrderItem>)params.get("items");
		render(jteOutput, jteHtmlInterceptor, user, order, items);
	}
}
