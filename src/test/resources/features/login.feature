Feature: Sistema Bancário

  Scenario: Cadastrar e logar com cliente
    Given que acesso o sistema bancário
    When cadastro um novo cliente
    And realizo login com o cliente cadastrado
    Then o login deve ser realizado com sucesso