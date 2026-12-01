# Compatibilidade do cliente próprio SAMP SHAY

## Decisão atual

O projeto deixou de buscar um cliente SA-MP de terceiros para incorporar ou iniciar. O SAMP SHAY será desenvolvido como cliente multiplayer próprio, com interface Android, núcleo C++/JNI, implementação do protocolo e integração do motor GTA no próprio aplicativo.

Não será copiado nem incorporado código-fonte, biblioteca ou APK de outros clientes. Documentação pública e especificações abertas poderão ser consultadas como referências comportamentais para uma implementação independente.

## Versão-alvo

**GTA: San Andreas Android 2.10**, com suporte planejado a ARM32 (armeabi-v7a) e ARM64 (arm64-v8a).

A versão 2.10 é uma referência de desenvolvimento, não uma garantia de compatibilidade. O app ainda precisa validar os arquivos locais do jogo, arquitetura, dependências e inicialização do motor em aparelho real.

## Uso dos arquivos do jogo

- O usuário deve fornecer os arquivos de uma cópia legítima do GTA.
- O repositório e os APKs gerados pelo CI não podem conter APK/OBB, libGTASA.so, mapas, áudio, fontes comerciais ou outros ativos proprietários.
- A importação deverá ser iniciada pelo usuário usando o seletor de arquivos do Android.
- O app deverá validar versão/arquitetura e explicar arquivos ausentes ou incompatíveis.
- Não enviar os arquivos do jogo para servidores externos.
- Não contornar licenças, autenticação ou proteções do jogo.

## Implementação própria

1. Camada Kotlin para interface, seleção de arquivos e ciclo de vida Android.
2. Ponte JNI com fronteira explícita e tratamento de erros.
3. Núcleo C++ próprio, com transporte UDP e codificação de pacotes.
4. Implementação independente do protocolo SA-MP, incluindo handshake, RPCs e sincronização.
5. Host do motor GTA 2.10 usando arquivos locais fornecidos pelo usuário.
6. Renderização, controles touch, HUD e overlays desenvolvidos no SAMP SHAY.

A ordem e os detalhes estão em [CLIENT_ARCHITECTURE.md](CLIENT_ARCHITECTURE.md).

## Estado técnico verificado

- [x] App Android Kotlin/Compose existente.
- [x] Biblioteca C++ própria inicializada por JNI.
- [x] Configuração de build para armeabi-v7a e arm64-v8a.
- [x] CI configurado para instalar NDK e CMake.
- [ ] Verificação dos arquivos locais do GTA 2.10.
- [ ] Carregamento e renderização do motor GTA.
- [ ] Transporte e protocolo SA-MP.
- [ ] Sincronização de jogadores, veículos e entidades.
- [ ] Teste de conexão real com servidor autorizado.

O bootstrap nativo não é um cliente funcional. O jogo ainda não inicia dentro do SAMP SHAY e nenhuma conexão multiplayer deve ser apresentada como funcional até passar pelos testes.

## Regras permanentes

- Não copiar ou incorporar código de clientes de terceiros.
- Não distribuir arquivos proprietários do GTA.
- Não solicitar permissão de microfone nem implementar chat de voz.
- Não exibir ping, quantidade de jogadores ou status de conexão fictícios.
- Não prometer compatibilidade universal ou compatibilidade com anti-cheat sem testes.
- Preservar ARM32 e ARM64 enquanto a versão-alvo exigir ambos.
