# SAMP SHAY

Aplicativo Android em desenvolvimento para organizar e iniciar sessões de multiplayer de GTA: San Andreas.

## Estado atual

- [x] Estrutura Android nativa com Kotlin e Jetpack Compose.
- [x] Interface inicial em português, com tema escuro.
- [x] Pipeline do GitHub Actions para compilar e publicar o APK de depuração como artefato.
- [ ] Cadastro e consulta real de servidores.
- [ ] Validação do cliente multiplayer e da compatibilidade com instalações legítimas do jogo.
- [ ] Integração de gameplay multiplayer.

## Requisitos planejados

- Android 8.0 (API 26) ou superior.
- Arquivos do jogo fornecidos pelo próprio usuário a partir de uma cópia legítima.
- Suporte a dispositivos ARM32/ARM64 a ser definido após a validação do cliente.

## Desenvolvimento

O app usa Kotlin, Android Gradle Plugin e Jetpack Compose. O workflow **Android CI** executa `gradle assembleDebug` e publica o APK de depuração.

## Compatibilidade multiplayer

A interface/launcher e o cliente que executa o jogo são componentes diferentes. A tela inicial ainda não conecta a servidores. A compatibilidade com a antiga versão Android 1.08 não está confirmada; consulte [docs/CLIENT_COMPATIBILITY.md](docs/CLIENT_COMPATIBILITY.md).

O projeto não distribui arquivos proprietários do GTA: San Andreas.
