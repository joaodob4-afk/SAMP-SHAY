# Pesquisa técnica: arquivos e inicialização do GTA Android 2.10

## Objetivo

Registrar requisitos observados em documentação pública de projetos Android que executam o motor móvel do GTA San Andreas. Esta pesquisa serve apenas para identificar dependências e perguntas técnicas. Nenhum código, biblioteca, asset ou implementação de outro cliente será copiado para o SAMP SHAY.

## O que a documentação pública indica

Um cliente Android público baseado no motor GTA 2.10 documenta que os arquivos do jogo vêm de duas origens distintas da instalação legítima:

1. APK do jogo: bibliotecas nativas específicas da ABI e conteúdo de `assets/`.
2. Arquivos OBB: dados do mundo, áudio, modelos, texturas e demais recursos.

Para a configuração ARM64 descrita por esse projeto, a documentação lista três bibliotecas do jogo:
- `libGTASA.so`
- `libSCAnd.so`
- `libOpenAL64.so`

Ela também lista dados necessários como `data/default.dat`, `data/gta.dat`, `data/handling.cfg`, `texdb/gta3.img` e arquivos de menu/texturas. A ausência de dados essenciais impede a inicialização do jogo. Fonte: README público do projeto MTA SA Neon Android, seção de pré-requisitos e instalação.

## O que isso significa para o SAMP SHAY

- Encontrar apenas `libGTASA.so` não basta para declarar uma instalação pronta.
- A verificação atual do SAMP SHAY é preliminar: procura alguns nomes, mas ainda não valida as três bibliotecas, os dados do APK/OBB, a versão exata, a integridade ou a ABI.
- A documentação consultada descreve ARM64. Ela não comprova os nomes/arquivos equivalentes para ARM32; isso precisa ser levantado separadamente antes de afirmar suporte funcional a armeabi-v7a.
- A existência das bibliotecas também não prova que basta carregá-las com `dlopen`. Ainda precisamos conhecer e validar a ordem de inicialização, dependências, símbolos JNI/Android, contexto EGL/OpenGL, áudio, caminhos de dados e ciclo de vida da Activity.
- A lista de arquivos desse projeto é uma referência de investigação, não uma lista definitiva ou garantia para toda distribuição 2.10.

## Plano de investigação independente

1. Melhorar o verificador para identificar arquivos esperados por ABI sem ler nem enviar conteúdo proprietário.
2. Quando houver arquivos legítimos fornecidos pelo usuário, verificar nomes, tamanhos e cabeçalhos/arquitetura ELF localmente; não presumir versão apenas pelo nome.
3. Separar diagnóstico de arquivos de qualquer tentativa de iniciar o motor.
4. Projetar um teste isolado de carregamento de bibliotecas, primeiro em processo de diagnóstico e sem iniciar gameplay.
5. Mapear dependências e sequência de inicialização somente com informações técnicas permitidas e testes locais.
6. Só depois criar uma superfície de renderização e integrar o ciclo de vida Android.
7. Manter a implementação de protocolo multiplayer independente do host do motor.

## Referências consultadas

- MTA SA Neon Android — README e requisitos de arquivos do GTA 2.10: https://github.com/samuk190/mta-sa-neon-android
- MTA SA Neon Android — release notes que reafirmam que os arquivos proprietários não são incluídos e devem vir da cópia do usuário: https://github.com/samuk190/mta-sa-neon-android/releases
- Android Developers — suporte a bibliotecas nativas por ABI (ARM32 e ARM64): https://developer.android.com/games/optimize/64-bit

## Limitações e integridade

O projeto de referência é um cliente MTA, não o SAMP SHAY, e seus requisitos não provam compatibilidade com o protocolo SA-MP. Não reutilizar código-fonte, bibliotecas, recursos, credenciais ou ativos desse projeto. O SAMP SHAY continua sendo uma implementação independente e não deve redistribuir arquivos do GTA.
