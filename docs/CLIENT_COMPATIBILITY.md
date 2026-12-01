# Pesquisa de compatibilidade do cliente multiplayer

## Objetivo e decisão atual

O SAMP SHAY terá interface própria, mas utilizará um cliente multiplayer existente e compatível, em vez de tentar implementar sozinho o motor do GTA e o protocolo SA-MP.

**Versão de referência escolhida: GTA: San Andreas Android 2.10.** A antiga referência 1.08 foi abandonada porque os clientes móveis examinados documentam suporte a versões Android mais recentes, especialmente 2.10. Isso é uma decisão de desenvolvimento, não uma confirmação de que o aparelho do usuário já tenha essa versão instalada.

## Candidato para avaliação

- [XiaoNiaoa/samp-mobile](https://github.com/XiaoNiaoa/samp-mobile): o README indexado descreve um cliente para GTA:SA Android v2.10, com builds ARM64 e armeabi-v7a. O repositório aparece com licença GPL-3.0. É o candidato prioritário para uma auditoria de código e integração, mas ainda não foi incorporado nem testado no aparelho.
- [kuzia15/SAMP-Mobile](https://github.com/kuzia15/SAMP-Mobile): mantém branches específicas para GTA-2.10 (ARM32/ARM64) e GTA-2.11 (ARM64). A página principal não apresenta uma licença clara; não copiar nem incorporar código sem confirmar a licença e a procedência.
- [SA-MP-Android/App](https://github.com/SA-MP-Android/App): descreve um cliente Android ARM32/ARM64 que carrega a biblioteca do motor do GTA em tempo de execução e não inclui os arquivos do jogo. A licença não foi confirmada nesta análise; não reutilizar código sem autorização/licença clara.
- [Posicionamento histórico do open.mp sobre SA-MP Android](https://open.mp/pl/blog/samp-mobile): a equipe open.mp declarou que não apoiava o cliente Android então existente por questões de procedência do código e manifestou interesse em uma alternativa legal.
- [Guia oficial do open.mp para problemas do cliente PC](https://open.mp/docs/client/CommonClientIssues): documenta requisitos do cliente PC; não deve ser usado como prova de compatibilidade Android.

## Arquitetura pretendida

1. Manter o SAMP SHAY como launcher independente, com interface própria e dados locais.
2. Preferir detectar e iniciar um cliente multiplayer compatível já instalado, se o cliente oferecer um fluxo de inicialização externo documentado.
3. Não copiar código nativo, bibliotecas ou assets de terceiros para dentro do SAMP SHAY até concluir a auditoria da licença, dos avisos de copyright e das dependências.
4. Não incluir APK, OBB, bibliotecas proprietárias ou dados do GTA no repositório.
5. Não distribuir arquivos do jogo; o usuário deve fornecer uma instalação legítima.
6. Não apresentar a lista de servidores ou o botão de conexão como funcionais até existir uma integração real e testada.
7. A GPL-3.0 do candidato XiaoNiaoa exige uma análise de obrigações antes de qualquer redistribuição ou combinação de código. A alternativa inicial mais simples é manter o cliente como aplicativo separado e apenas iniciá-lo por um mecanismo público/documentado, se houver.

## Validações antes da integração

- Confirmar que o repositório candidato e sua licença continuam acessíveis e revisar LICENSE, NOTICE e licenças de terceiros.
- Confirmar a versão exata do pacote GTA Android 2.10 e se o cliente exige arquivos/runtime extraídos da cópia do usuário.
- Confirmar ABI do aparelho (armeabi-v7a ou arm64-v8a), versão Android e memória disponível.
- Identificar package ID, Activity de entrada e se existe API/intent pública para abrir o cliente ou um servidor. Não adivinhar esses identificadores.
- Fazer um teste de inicialização offline antes de testar consulta/conexão a servidor.
- Validar conexão, sincronização, chat, veículos, diálogos e objetos em um servidor de teste autorizado.
- Não solicitar permissão de microfone nem implementar chat de voz: não faz parte do escopo do SAMP SHAY.

## Status

A versão-base de desenvolvimento passou a ser GTA Android 2.10. O cliente XiaoNiaoa é apenas um candidato para auditoria; nenhum cliente multiplayer foi incorporado e a interface atual continua sendo somente a fundação do launcher.
