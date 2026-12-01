# Pesquisa de compatibilidade do cliente multiplayer

## Objetivo e decisão atual

O SAMP SHAY terá interface própria e utilizará um cliente multiplayer existente, em vez de implementar sozinho o motor do GTA e o protocolo SA-MP.

**Versão de referência: GTA: San Andreas Android 2.10.** É a versão documentada por um dos clientes examinados. Isso não confirma que o aparelho do usuário já tenha essa versão instalada ou que todo servidor Android aceite qualquer instalação 2.10.

## Auditoria dos clientes encontrados

### kuzia15/SAMP-Mobile — GTA-2.10

- Repositório: https://github.com/kuzia15/SAMP-Mobile/tree/GTA-2.10
- A branch GTA-2.10 declara suporte a ARM32 e ARM64.
- O manifesto declara package ID `com.samp.mobile` e Activity de entrada `com.samp.mobile.game.SAMP`.
- O manifesto só declara o filtro LAUNCHER na Activity de jogo; não foi encontrada uma API/intent pública para encaminhar IP, porta ou nickname a partir do SAMP SHAY.
- O manifesto solicita várias permissões amplas, incluindo `RECORD_AUDIO`, `MANAGE_EXTERNAL_STORAGE`, `REQUEST_INSTALL_PACKAGES` e permissões antigas de armazenamento. O SAMP SHAY não solicitará microfone nem implementará voz; não podemos remover permissões de um APK de terceiros sem reconstruir e auditar o cliente.
- O build.gradle contém credenciais de assinatura de teste hard-coded. Não usar nem reutilizar essa chave ou credenciais.
- O repositório não declara uma licença open-source reconhecida no metadado GitHub e o README limita o uso a pesquisa/educação. **Não copiar, modificar, redistribuir ou incorporar o código/APK sem autorização e esclarecimento formal da licença.**
- Conclusão: referência técnica útil para estudar compatibilidade 2.10, mas não é um candidato aprovado para integração/redistribuição.

### XiaoNiaoa/samp-mobile

- Resultado de pesquisa recente descrevia um cliente GTA Android 2.10, ARM32/ARM64 e GPL-3.0.
- Na verificação direta atual, GitHub respondeu 404 para o repositório. Portanto, o código, a licença e os avisos não puderam ser auditados diretamente.
- O README indexado descrevia um aplicativo completo com launcher próprio, código nativo e preparação dos arquivos do jogo, não uma biblioteca simples. Também descrevia modos de build que podem empacotar dados proprietários do GTA, que não devem ser redistribuídos.
- Conclusão: não tratar como candidato disponível nem como licença confirmada enquanto o repositório não estiver acessível para auditoria.

### SA-MP-Android/App

- Repositório: https://github.com/SA-MP-Android/App
- README descreve um cliente completo com launcher, overlays e suporte ARM32/ARM64. As releases incluem APKs, mas o README não documenta especificamente compatibilidade com GTA Android 2.10.
- O metadado GitHub não declara uma licença. A listagem de arquivos consultada apresenta README e imagens, sem código-fonte de integração para auditar.
- Conclusão: não copiar nem incorporar; versão do GTA e licença permanecem sem confirmação.

## Arquitetura pretendida para o SAMP SHAY

1. Manter o SAMP SHAY como launcher independente, com interface própria e dados locais.
2. Preferir detectar e abrir um cliente multiplayer separado, apenas se a instalação e o mecanismo de inicialização forem públicos e documentados.
3. Não assumir que abrir o app externo permitirá enviar servidor, porta ou nickname. Sem intent/API pública, o usuário teria de selecionar/conectar ao servidor dentro do cliente.
4. Não copiar código nativo, bibliotecas ou assets de terceiros até concluir auditoria da licença, dos avisos de copyright e das dependências.
5. Não incluir APK, OBB, bibliotecas proprietárias ou dados do GTA no repositório.
6. Não distribuir arquivos do jogo; o usuário deve fornecer uma instalação legítima.
7. Não apresentar a lista de servidores ou o botão de conexão do SAMP SHAY como funcionais até existir uma integração real e testada.
8. Não solicitar permissão de microfone nem implementar chat de voz no SAMP SHAY.

## Validações antes da integração

- Encontrar um cliente com licença clara e código-fonte acessível, ou autorização explícita para a forma de uso pretendida.
- Confirmar a versão exata do pacote GTA Android 2.10 e se o cliente exige arquivos/runtime extraídos da cópia do usuário.
- Confirmar ABI do aparelho (armeabi-v7a ou arm64-v8a), versão Android e memória disponível.
- Identificar package ID, Activity de entrada e se existe API/intent pública para abrir o cliente e encaminhar um servidor. Não adivinhar esses identificadores.
- Fazer um teste de inicialização offline antes de testar conexão a servidor.
- Validar conexão, sincronização, chat de texto, veículos, diálogos e objetos em um servidor de teste autorizado.
- Verificar permissões solicitadas pelo cliente escolhido. O SAMP SHAY não precisa implementar voz; permissões do cliente externo não devem ser atribuídas ao nosso app.

## Status

GTA Android 2.10 permanece como referência de desenvolvimento. **Ainda não há cliente aprovado para integração.** O kuzia15/SAMP-Mobile serve como referência técnica de 2.10, mas a licença e as permissões impedem adotá-lo sem esclarecimentos. O SAMP SHAY continua sendo a fundação do launcher, sem conexão multiplayer funcional.
