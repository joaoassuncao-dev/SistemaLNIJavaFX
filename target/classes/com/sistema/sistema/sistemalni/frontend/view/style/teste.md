ABAS = (dados.view = "DadosController", tipos.view = "TiposController)

dados.view "DadosController"= (botoes(cadastrar -> formularioDados.view, alterar, excluir, buscar))

tipos.view "TiposController"= (botoes(cadastrar -> formularioTipos.view, alterar, excluir, buscar))

formularioDados.view "FormularioController"
formularioTipos.view "FormularioController"

FormularioController (

    @FXML
    salvarDados(
        ...
        funcaotaltalDados()
    )

    funcaotaltalDados(
        ...
    )

    @FXML
    salvarTipos(
        ...
        funcaotalTipos()
    )

    funcaoTipos(
        
    )

)