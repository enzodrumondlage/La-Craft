package br.com.vozdacriacao;
import com.google.gson.JsonParser;
public final class TesteInferenciaJNI {
    public static void main(String[] args){
        int codigo=1;
        try{
            String instrucao="Você planeja itens para Minecraft. Responda JSON com quatro campos: nome, tipo, id, quantidade. O campo tipo deve ser exatamente item. O campo id é o identificador do recurso, não o tipo. Exemplo para uma maçã: {\"nome\":\"Maçã\",\"tipo\":\"item\",\"id\":\"minecraft:apple\",\"quantidade\":1}. Catálogo de itens: minecraft:stone (pedra), minecraft:apple (maçã).";
            String erro="";
            for(int tentativa=0;tentativa<3;tentativa++){
                String r=IAIntegrada.gerar(instrucao,"Crie uma pedra no Minecraft."+erro);
                try{
                    var o=JsonParser.parseString(r).getAsJsonObject();
                    if(o.has("id")&&o.has("tipo")&&o.get("id").getAsString().equals("minecraft:stone")&&o.get("tipo").getAsString().equals("item")&&o.get("quantidade").getAsInt()==1){
                        System.out.println("Inferência JNI validada: "+r);codigo=0;break;
                    }
                }catch(RuntimeException e){System.err.println("JSON inválido: "+e.getMessage());}
                System.err.println("Plano incorreto: "+r);
                erro=" Corrija os campos: tipo deve ser item e id deve conter o ID de pedra do catálogo.";
            }
        }catch(Throwable e){e.printStackTrace();}
        finally{IAIntegrada.fechar();}
        System.exit(codigo);
    }
}
