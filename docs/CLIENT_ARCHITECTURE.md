# Arquitetura do cliente próprio SAMP SHAY

## Decisão do projeto

O SAMP SHAY será um cliente multiplayer Android independente. Não será apenas um launcher e não dependerá de outro APK SA-MP instalado.

A implementação de protocolo, interface, ferramentas e código nativo do SAMP SHAY será escrita para este repositório. Documentação pública de protocolos e especificações abertas podem ser usadas como referência comportamental; código-fonte de outros clientes não será copiado nem incorporado.

O jogo original não será redistribuído. O usuário deverá fornecer os arquivos de uma cópia legítima de GTA: San Andreas Android 2.10. O projeto não inclui APK, OBB, libGTASA.so, mapas, áudio ou outros ativos proprietários.

## Camadas

1. **Android / Kotlin** — interface, navegação, servidores favoritos, configurações, importação de arquivos selecionados pelo usuário e permissões.
2. **Ponte JNI** — fronteira pequena e explícita entre Kotlin e C++. Não deve carregar arquivos do jogo sem validação.
3. **Núcleo C++ próprio** — ciclo de vida, diagnósticos, transporte UDP, codificação/decodificação de pacotes e testes unitários.
4. **Protocolo SA-MP** — handshake, autenticação, RPCs, estado de jogadores/veículos, chat de texto e sincronização. Implementar em etapas e validar com servidor de teste autorizado.
5. **Host do motor GTA 2.10** — camada separada que verifica ABI/versão dos arquivos fornecidos pelo usuário e integra o motor instalado localmente. Não redistribuir nem modificar os arquivos originais.
6. **Renderização e controles** — superfície do jogo, ciclo de renderização, controles touch, HUD e overlays próprios.

## Estado implementado nesta etapa

- A aplicação compila uma biblioteca C++ própria para armeabi-v7a e arm64-v8a.
- Kotlin consegue consultar o estado do núcleo via JNI.
- O status exibido deixa explícito que o motor GTA e o protocolo SA-MP ainda não foram integrados.
- O CI instala NDK e CMake e compila os alvos nativos no APK.

Isso é somente o bootstrap nativo; não é ainda um cliente jogável nem uma conexão SA-MP funcional.

## Etapas de desenvolvimento

### Fase 1 — fundação nativa
- Compilar C++ para ARM32 e ARM64.
- Definir interfaces JNI estáveis e tratamento de falhas.
- Adicionar testes nativos e diagnóstico de ABI.
- Manter o APK sem arquivos proprietários do GTA.

### Fase 2 — arquivos locais do jogo
- Criar fluxo de seleção/importação usando o seletor de arquivos Android.
- Validar estrutura, versão e arquitetura sem enviar arquivos para a rede.
- Não contornar proteções do Android nem exigir permissões amplas de armazenamento.
- Exibir erros claros para arquivos ausentes ou incompatíveis.

### Fase 3 — protocolo e transporte
- Separar UDP/RakNet do protocolo SA-MP e da lógica de gameplay.
- Documentar cada pacote implementado e sua origem normativa/pública.
- Implementar primeiro consulta/handshake e autenticação, depois RPCs e sincronização.
- Não mostrar ping, jogadores ou estado de conexão inventados.
- Testar com servidor privado/autorizado antes de declarar compatibilidade geral.

### Fase 4 — motor do jogo
- Investigar a interface técnica necessária para inicializar o motor GTA 2.10 fornecido pelo usuário.
- Implementar integração específica por ABI, isolada do protocolo.
- Não presumir que carregar uma biblioteca compartilhada seja suficiente: dependências, contexto gráfico, símbolos, inicialização e ciclo de vida precisam ser validados.
- Se a integração exigir técnicas incompatíveis com segurança/estabilidade Android, documentar a limitação em vez de simular funcionamento.

### Fase 5 — experiência jogável
- Renderização em tela cheia e ciclo de vida Android.
- Controles touch e HUD configurável.
- Chat somente de texto, lista de jogadores e diálogos.
- Testes de reconexão, perda de rede, suspensão/retomada e estabilidade prolongada.

## Regras técnicas e de segurança

- Não incluir ou distribuir conteúdo proprietário do GTA.
- Não solicitar microfone nem implementar chat de voz.
- Não incorporar código, bibliotecas ou assets de clientes de terceiros.
- Não reutilizar keystores, senhas ou credenciais de outros projetos.
- Não afirmar que o jogo inicia, conecta ou sincroniza antes de teste real em aparelho.
- Preservar suporte a ARM32 e ARM64 enquanto a dependência do motor exigir ambas.
- Manter as alterações em branch/PR; não fazer commits diretamente em main.

## Limitações conhecidas

A compatibilidade completa com servidores SA-MP depende de implementar corretamente muitos pacotes, RPCs e regras de sincronização, além da integração com o motor GTA 2.10. Um núcleo nativo compilável não demonstra essa compatibilidade. Servidores podem usar verificações próprias e comportamentos não documentados; não se promete compatibilidade universal nem evasão de anti-cheat.
