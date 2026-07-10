# Editor de Texto - JavaFX



Um editor de texto simples desenvolvido em Java utilizando a biblioteca **JavaFX**, com funcionalidade de salvar o conteúdo digitado em um arquivo `.txt` através de uma interface gráfica.

## Sobre o projeto

Este projeto foi criado como exercício prático de programação orientada a objetos e interfaces gráficas em Java, aplicando conceitos fundamentais do JavaFX para construção de aplicações desktop.

## Conceitos utilizados

### JavaFX - Estrutura básica de uma aplicação
- **`Application`**: classe abstrata que toda aplicação JavaFX precisa estender. Ela gerencia o ciclo de vida da aplicação.
- **`Stage`**: representa a janela principal da aplicação (o "palco").
- **`Scene`**: representa o conteúdo exibido dentro do `Stage`, contendo os componentes visuais e definindo dimensões (neste caso, 800x600).
- Método **`start()`**: ponto de entrada da interface gráfica, onde os componentes são criados e configurados.
- Método **`launch()`**: inicia o ciclo de vida do JavaFX a partir do `main`.

### Componentes de interface (Controls)
- **`TextArea`**: componente que permite ao usuário digitar e editar texto em múltiplas linhas.
- **`Button`**: botão que dispara uma ação quando clicado.
- **`ToolBar`**: barra de ferramentas usada para agrupar botões e outros controles, posicionada no topo da janela.

### Layout
- **`BorderPane`**: gerenciador de layout que organiza os componentes em cinco regiões (top, bottom, left, right, center). Aqui foi usado para posicionar a barra de ferramentas no topo (`setTop`) e a área de texto no centro (`setCenter`).

### Tratamento de eventos
- **Expressão lambda** (`e -> salvarTexto(areaEditavel)`): forma moderna e concisa de implementar a interface funcional `EventHandler`, definindo o que acontece quando o botão "Salvar" é clicado, sem precisar criar uma classe anônima completa.

### Manipulação de arquivos
- **`FileChooser`**: componente do JavaFX que abre a caixa de diálogo nativa do sistema operacional para o usuário escolher onde salvar o arquivo.
- **`File`**: representa o arquivo selecionado pelo usuário.
- **`PrintWriter`**: utilizado para escrever o texto digitado no arquivo escolhido.
- **Try-with-resources**: o bloco `try (PrintWriter writer = new PrintWriter(file))` garante o fechamento automático do recurso (`writer`) ao final do bloco, mesmo que ocorra uma exceção, evitando vazamento de recursos.

### Tratamento de exceções
- **`try/catch`**: utilizado para capturar possíveis erros durante a escrita do arquivo (por exemplo, problemas de permissão ou caminho inválido), evitando que a aplicação quebre inesperadamente.

## Como executar

Pré-requisitos:
- JDK instalado (com suporte a JavaFX ou biblioteca JavaFX configurada separadamente, dependendo da versão do Java)
- SDK do JavaFX configurado no projeto (caso esteja usando Java 11+)

```bash
javac --module-path /caminho/para/javafx/lib --add-modules javafx.controls ProjetoEditorDeTexto.java
java --module-path /caminho/para/javafx/lib --add-modules javafx.controls ProjetoEditorDeTexto
```

## Funcionalidades

- Digitar e editar texto livremente na área central
- Salvar o conteúdo digitado em um arquivo `.txt` escolhendo o local através de uma caixa de diálogo
