# Pesquisa de compatibilidade do cliente multiplayer

## Objetivo solicitado

Investigar um aplicativo Android SAMP SHAY com interface própria e moderna, tendo como referência a versão clássica Android 1.08 do GTA: San Andreas e a conexão a servidores SA-MP.

## Conclusão inicial

**Ainda não há base técnica suficiente para prometer compatibilidade com GTA SA Android 1.08.** A versão do jogo e a versão do cliente multiplayer precisam ser identificadas separadamente. Um launcher Kotlin/Compose não implementa, por si só, o protocolo multiplayer, a sincronização de jogadores, o HUD de jogo nem a integração com o motor nativo.

Há projetos públicos recentes de clientes móveis que documentam suporte às versões Android 2.10 e 2.11, com bibliotecas nativas ARM32/ARM64. Isso não comprova suporte à versão 1.08.

## Fontes técnicas examinadas

- [kuzia15/SAMP-Mobile](https://github.com/kuzia15/SAMP-Mobile): o README informa branches de código específicas para GTA-2.10 e GTA-2.11. O repositório não declara uma licença no metadado consultado. Não copiar nem incorporar código até que a licença e os direitos de redistribuição sejam verificados.
- [SA-MP-Android/App](https://github.com/SA-MP-Android/App): descreve um cliente Android ARM32/ARM64 que carrega a biblioteca do motor do GTA em tempo de execução e não inclui os arquivos do jogo. Também não foi identificada licença no metadado consultado; não reutilizar código sem autorização/licença clara.
- [Posicionamento histórico do open.mp sobre SA-MP Android](https://open.mp/pl/blog/samp-mobile): a equipe open.mp declarou que não apoiava o cliente Android então existente por questões de procedência do código e manifestou interesse em uma alternativa legal.
- [Guia oficial do open.mp para problemas do cliente PC](https://open.mp/docs/client/CommonClientIssues): documenta requisitos do cliente PC; não deve ser usado como prova de compatibilidade Android.

## Decisões de engenharia

1. Manter o launcher independente do motor do jogo.
2. Não incluir APK, OBB, bibliotecas proprietárias ou dados do GTA no repositório.
3. Não reutilizar código de terceiros sem licença compatível e procedência verificável.
4. Antes de integrar um cliente, confirmar versão exata do GTA Android, ABI (armeabi-v7a/arm64-v8a), versão do Android e permissões de acesso aos arquivos.
5. Implementar o protocolo e a integração nativa apenas com especificações/código cuja utilização seja permitida.
6. Não apresentar a lista de servidores ou o botão de conexão como funcionais até existir uma implementação real e testada.

## Próximos testes necessários

- Identificar exatamente o pacote e a versão do GTA clássico 1.08 a que o usuário se refere.
- Confirmar se o aparelho alvo é ARM32 ou ARM64 e a versão do Android.
- Avaliar se o cliente multiplayer disponível aceita essa versão do motor ou exige outra versão.
- Fazer um teste de inicialização offline antes de testar consulta/conexão a servidor.
- Validar conexão, sincronização, chat, veículos, diálogos e objetos em um servidor de teste autorizado.

## Status

Pesquisa preliminar. Nenhum cliente multiplayer foi incorporado e a interface atual é apenas a fundação do launcher.
