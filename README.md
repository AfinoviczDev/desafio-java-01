Projeto JAVA para resolução do desafio 1 do curso DevSuperior.
Nesse desafio eu teria que gerar um projeto utilizando Spring Boot, configurar componentes Spring e injeção de dependência e implementar um projeto onde o usuário informaria um código de um produto,
um valor básico desse produto e um valor de disconto.
O programa ao final deveria exibir o código do produto e o valor final.
Esse valor final seria o VALOR BÁSICO - VALOR DO DESCONTO(VALOR/100) + CUSTO DO FRETE.

Construí a entidade order, com os atributos de Valor basico, valor de desconto e código do produto.
E dois serviços, o OrderService e o ShippingService, onde o shipping service fazia uma lógica de IF, através de um método
pegando o valor basico do produto, e dependendo do valor ele retorna um valor do frete.
No order service, construí um método para que fizesse toda a lógica de soma e subtração dos valores.
