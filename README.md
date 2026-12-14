proof:
The new system behaves exactly like the original: pizza costs 120.0, burger costs 90.0, and sushi still returns "Error: not on the menu". Scaling works because a second Orders Service on port 8083 handled an order using the single Menu Service on port 8081. Data is separated because a menu request to the Orders Service and an order request to the Menu Service both returned "404 Not Found", so the only link between them is the Menu Service's HTTP API. Each service runs as its own process, so the Menu Service can be restarted without restarting the Orders Service.


PS D: \IS third year\sw\menu-service> \sw\menu-service> -x POST "localhost: "localhost: customer-Sara&item-pizza"
Order for pizza costs 120.0 EGP
• PS D: \IS third year\sw \menu-service> curl.exe -X POST "localhost: 8082/orders?customer=Sara&item=sushi"
Error: not on the menu
• PS D: \IS third year\sw \menu-service> curl.exe "localhost: 8081/menu/price?item-pizza"
120.0
 PS D: \IS third year\sw\menu-service› |