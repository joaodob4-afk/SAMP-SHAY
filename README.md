# SAMP SHAY

Cliente multiplayer Android próprio para GTA: San Andreas, em desenvolvimento.

## Objetivo

O SAMP SHAY está sendo desenvolvido como um cliente multiplayer completo, com interface, núcleo nativo e protocolo próprios. O objetivo é iniciar a experiência de jogo dentro do próprio SAMP SHAY, sem exigir outro cliente SA-MP instalado.

## Estado atual

- [x] Estrutura Android nativa com Kotlin e Jetpack Compose.
- [x] Interface inicial em português, com tema escuro.
- [x] Cadastro e armazenamento local de servidores.
- [x] Biblioteca C++ própria compilada via JNI para ARM32 e ARM64.
- [x] Pipeline do GitHub Actions com Android SDK, NDK e CMake.
- [ ] Importação e validação dos arquivos GTA 2.10 fornecidos pelo usuário.
- [ ] Inicialização e renderização do motor GTA no próprio app.
- [ ] Implementação do protocolo SA-MP e sincronização.
- [ ] Testes reais em aparelho e conexão a servidor autorizado.

**Importante:** o núcleo C++ atual é apenas uma base inicial. O jogo ainda não inicia e a conexão multiplayer ainda não funciona.

## Requisitos planejados

- Android 8.0 (API 26) ou superior.
- GTA: San Andreas Android 2.10 como versão de referência.
- Arquivos do jogo fornecidos pelo próprio usuário a partir de uma cópia legítima.
- Suporte ARM32 (armeabi-v7a) e ARM64 (arm64-v8a).

## Desenvolvimento

O app usa Kotlin, Jetpack Compose, C++17, JNI, Android NDK e CMake. O workflow **Android CI** executa `gradle assembleDebug` e publica o APK de depuração como artefato.

Consulte [docs/CLIENT_ARCHITECTURE.md](docs/CLIENT_ARCHITECTURE.md) para a arquitetura e as etapas de implementação.

## Integridade e escopo

- O projeto não copia código-fonte de outros clientes multiplayer.
- Documentação e especificações públicas podem ser usadas como referência para uma implementação independente.
- O projeto não distribui APK, OBB, bibliotecas ou outros arquivos proprietários do GTA.
- O usuário deverá fornecer uma instalação legítima do jogo.
- Não há chat de voz nem permissão de microfone no escopo.
- Não declararemos compatibilidade real antes de testes em aparelho e servidor.
