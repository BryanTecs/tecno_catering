## Título do projeto 

Tecno Catering - Central de Pedidos

## Objetivo do projeto

O sistema **Tecno Catering – Central de Pedidos** é um portal desenvolvido para proporcionar excelência na gestão de catering (serviços de alimentação disponibilizados em apoio à rotina corporativa), através de ganhos mensuráveis de tempo, dinheiro e satisfação dos clientes e da equipe de trabalho.

## Status do projeto

Em desenvolvimento.

## Tecnologias Utilizadas

* Java (Maven, Swing e Hibernate);
* Banco de dados relacional (SGBD MySQL).

## Equipe

Bruno Silva, Desenvolvedor Fullstack em Java.

## Funcionalidades implantadas

### RF003: Cadastro de usuário

**Módulo/interface:** Cadastro

**Usuário(s):** Administrador

**Descrição:** o usuário poderá cadastrar um novo usuário do sistema. O usuário também poderá alterar ou inativar um cadastro existente.
Para cadastrar um novo usuário, o usuário deverá informar ‘tipo de usuário’, ‘matrícula’, ‘nome’, ‘sobrenome’, cargo, ‘departamento’, ‘telefone’ e ‘e-mail’. Todos os campos deverão ser obrigatórios para efetivação do cadastro, com exceção do campo ‘telefone’. O sistema deverá gerar automaticamente o ‘nome completo’, com base nas informações de ‘nome’ e ‘sobrenome’, e o ‘id’ do usuário cadastrado. No campo ‘tipo de usuário’, usuário deverá ser capaz de atribuir um dos seguintes perfis ao usuário que será cadastrado: ‘Solicitante’, ‘Aprovador’, ‘Responsável Técnico’, ‘Fornecedor’ ou ‘Administrador’. Para alterar o cadastro de um usuário existente, o usuário deverá pesquisar o perfil através de campos de busca, informando ‘id, ‘matrícula’, ‘nome’, ‘sobrenome’ ou ‘e-mail’ do usuário. O usuário deverá ser capaz de exibir todos os atributos no cadastro existente, e depois modificar ou inativar um cadastro existente. O usuário deverá ser capaz de modificar todos os atributos no cadastro existente, com exceção de ‘código de identificação’ e ‘matrícula’. 
