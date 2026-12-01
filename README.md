# SAMP SHAY

Aplicativo Android em desenvolvimento para organizar e iniciar sessões de multiplayer de GTA: San Andreas.

## Estado atual

- [x] Estrutura Android nativa com Kotlin e Jetpack Compose.
- [x] Interface inicial em português, com tema escuro.
- [x] Cadastro e armazenamento local de servidores.
- [x] Pipeline do GitHub Actions para compilar e publicar o APK de depuração como artefato.
- [ ] Integração com um cliente multiplayer compatível.
- [ ] Validação em aparelho e conexão real a servidores.

## Requisitos planejados

- Android 8.0 (API 26) ou superior.
- GTA: San Andreas Android 2.10 como versão de referência.
- Arquivos do jogo fornecidos pelo próprio usuário a partir de uma cópia legítima.
- Suporte a ARM32/ARM64 conforme a compatibilidade do cliente escolhido.

## Desenvolvimento

O app usa Kotlin, Android Gradle Plugin e Jetpack Compose. O workflow **Android CI** executa `gradle assembleDebug` e publica o APK de depuração.

## Compatibilidade multiplayer

O SAMP SHAY será o launcher com interface própria; o cliente multiplayer será um componente separado. A versão de referência passou a ser GTA Android 2.10 porque os clientes móveis pesquisados documentam suporte a essa versão. O candidato prioritário ainda precisa passar por auditoria de licença, análise de integração e testes no aparelho. Consulte [docs/CLIENT_COMPATIBILITY.md](docs/CLIENT_COMPATIBILITY.md).

O projeto não distribui APK, OBB ou outros arquivos proprietários do GTA: San Andreas. Não há chat de voz nem permissão de microfone no escopo.
