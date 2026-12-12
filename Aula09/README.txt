AULA 09 - CONTROLE DE VEICULOS

O QUE O PROJETO FAZ
Este programa permite cadastrar, consultar, atualizar e remover veiculos de um estacionamento.
A interface foi feita com Java Swing e o acesso ao banco utiliza JDBC e PreparedStatement.

DADOS CADASTRADOS
- Placa (identificador do veiculo)
- Modelo
- Fabricante
- Ano de fabricacao

ANTES DE EXECUTAR
1. Abra o MySQL Workbench (ou outro cliente MySQL).
2. Execute o arquivo banco_de_dados.sql.
3. Abra Conexao.java e confira URL, USUARIO e SENHA.
   O projeto esta configurado inicialmente para usuario root sem senha.
   Se seu MySQL usa outra configuracao, altere esses dois campos.
4. Abra a pasta Aula09_Veiculos no VS Code com suporte a Java e Maven.
5. Aguarde o Maven baixar o driver do MySQL.
6. Execute a classe psv.Estacionamento ou psv.FrmVeiculo.

ORGANIZACAO
- VeiculoBean: guarda os dados de um veiculo.
- VeiculoDAO: contem os comandos SQL para cadastrar, atualizar, remover e consultar.
- Conexao: abre a conexao com o MySQL.
- FrmVeiculo: apresenta a tela e trata os botoes.
- Estacionamento: inicia o programa.

CONCEITOS PARA ESTUDAR
- Bean: classe que representa os dados de um objeto.
- DAO: classe que concentra o acesso ao banco de dados.
- JDBC: tecnologia Java usada para conversar com o banco.
- PreparedStatement: executa SQL usando parametros (?).
- ResultSet: permite ler os registros retornados por uma consulta.
- CRUD: Create, Read, Update e Delete (cadastrar, consultar, atualizar e remover).
- Swing: biblioteca Java para criar interfaces graficas.

OBSERVACAO
O projeto foi preparado como uma nova versao didatica da atividade de cadastro de veiculos.
Confira os requisitos passados pelo professor e teste a conexao com seu proprio MySQL antes de entregar.
