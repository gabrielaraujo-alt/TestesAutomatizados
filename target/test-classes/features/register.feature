Feature: Cadastro de usuário

Scenario: Cadastrar um novo usuário com sucesso
  Given que estou na página de cadastro
  When informo os dados válidos do usuário
  And clico no botão de registrar
  Then o usuário deve ser cadastrado com sucesso
  