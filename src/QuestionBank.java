import java.util.Random;

public class QuestionBank {
    private Question[] allQuestions;

    public QuestionBank() {
        allQuestions = new Question[40];
        loadQuestions();
    }

    private void loadQuestions() {
        // --- CATEGORÍA: SALUD (20 preguntas) ---
        allQuestions[0] = new Question("Salud", "¿Cada cuánto se suele desparasitar internamente a un perro o gato adulto?", new Answer[]{
            new Answer('A', "Solo una vez en la vida", false),
            new Answer('B', "Cada 5 años", false),
            new Answer('C', "Aproximadamente cada 3 meses", true)
        });
        allQuestions[1] = new Question("Salud", "¿Cuál es la temperatura corporal normal de un perro?", new Answer[]{
            new Answer('A', "Entre 38 y 39 °C", true),
            new Answer('B', "Entre 35 y 36 °C", false),
            new Answer('C', "Entre 41 y 42 °C", false)
        });
        allQuestions[2] = new Question("Salud", "¿Cuál de estos alimentos es tóxico para los gatos?", new Answer[]{
            new Answer('A', "Pollo cocido", false),
            new Answer('B', "Pescado cocido sin espinas", false),
            new Answer('C', "Cebolla", true)
        });
        allQuestions[3] = new Question("Salud", "¿Qué enfermedad pueden transmitir las garrapatas a los perros?", new Answer[]{
            new Answer('A', "Sarampión", false),
            new Answer('B', "Babesiosis", true),
            new Answer('C', "Gripe aviar", false)
        });
        allQuestions[4] = new Question("Salud", "¿Cada cuánto conviene cepillar a un gato de pelo largo?", new Answer[]{
            new Answer('A', "Una vez al año", false),
            new Answer('B', "Cada pocos meses", false),
            new Answer('C', "A diario o casi a diario", true)
        });
        allQuestions[5] = new Question("Salud", "¿Qué señal puede indicar que un perro está deshidratado?", new Answer[]{
            new Answer('A', "Encías secas y pegajosas", true),
            new Answer('B', "Orejas calientes", false),
            new Answer('C', "Mover mucho la cola", false)
        });
        allQuestions[6] = new Question("Salud", "¿Qué debes hacer si tu perro ha comido chocolate?", new Answer[]{
            new Answer('A', "Esperar a ver si se le pasa", false),
            new Answer('B', "Llamar al veterinario cuanto antes", true),
            new Answer('C', "Darle más comida para diluirlo", false)
        });
        allQuestions[7] = new Question("Salud", "¿Cuántas comidas al día necesita aproximadamente un cachorro?", new Answer[]{
            new Answer('A', "Una al día", false),
            new Answer('B', "Una cada dos días", false),
            new Answer('C', "Entre 3 y 4", true)
        });
        allQuestions[8] = new Question("Salud", "¿Por qué es importante cuidar los dientes de las mascotas?", new Answer[]{
            new Answer('A', "Para evitar sarro y enfermedades en las encías", true),
            new Answer('B', "Solo por estética", false),
            new Answer('C', "Porque así comen menos", false)
        });
        allQuestions[9] = new Question("Salud", "¿Cuál de estas plantas es peligrosa para los gatos?", new Answer[]{
            new Answer('A', "Albahaca", false),
            new Answer('B', "Lirio", true),
            new Answer('C', "Menta", false)
        });
        allQuestions[10] = new Question("Salud", "¿Qué es la parvovirosis?", new Answer[]{
            new Answer('A', "Una enfermedad vírica grave que afecta sobre todo a cachorros", true),
            new Answer('B', "Una alergia al polen", false),
            new Answer('C', "Un tipo de pulga", false)
        });
        allQuestions[11] = new Question("Salud", "¿Qué puede provocar el exceso de comida en una mascota?", new Answer[]{
            new Answer('A', "Que crezca más rápido", false),
            new Answer('B', "Obesidad y problemas articulares", true),
            new Answer('C', "Que viva más años", false)
        });
        allQuestions[12] = new Question("Salud", "¿Cada cuánto debería ir al veterinario un animal adulto sano?", new Answer[]{
            new Answer('A', "Solo cuando está enfermo", false),
            new Answer('B', "Cada 5 años", false),
            new Answer('C', "Al menos una vez al año", true)
        });
        allQuestions[13] = new Question("Salud", "¿Qué se debe usar para limpiar las orejas de un perro?", new Answer[]{
            new Answer('A', "Un limpiador específico de uso veterinario", true),
            new Answer('B', "Agua oxigenada", false),
            new Answer('C', "Alcohol", false)
        });
        allQuestions[14] = new Question("Salud", "¿Qué fruta es tóxica para los perros?", new Answer[]{
            new Answer('A', "Plátano", false),
            new Answer('B', "Uvas", true),
            new Answer('C', "Manzana sin pepitas", false)
        });
        allQuestions[15] = new Question("Salud", "¿Qué señal puede indicar que un gato está enfermo?", new Answer[]{
            new Answer('A', "Ronronear al acariciarlo", false),
            new Answer('B', "Jugar con una pelota", false),
            new Answer('C', "Dejar de comer y esconderse durante días", true)
        });
        allQuestions[16] = new Question("Salud", "¿Qué medicamentos humanos nunca debes dar a una mascota sin consultar al veterinario?", new Answer[]{
            new Answer('A', "Paracetamol e ibuprofeno", true),
            new Answer('B', "Ninguno, son seguros", false),
            new Answer('C', "Solo los jarabes", false)
        });
        allQuestions[17] = new Question("Salud", "¿Para qué sirve la pipeta antiparasitaria externa?", new Answer[]{
            new Answer('A', "Para dar brillo al pelo", false),
            new Answer('B', "Para proteger de pulgas y garrapatas", true),
            new Answer('C', "Para quitar el mal olor", false)
        });
        allQuestions[18] = new Question("Salud", "¿Qué tipo de ejercicio es el más adecuado para un perro mayor?", new Answer[]{
            new Answer('A', "Carreras largas y saltos", false),
            new Answer('B', "Ningún ejercicio", false),
            new Answer('C', "Paseos suaves y regulares", true)
        });
        allQuestions[19] = new Question("Salud", "¿Qué es un golpe de calor en un perro?", new Answer[]{
            new Answer('A', "Una subida peligrosa de la temperatura corporal", true),
            new Answer('B', "Un resfriado leve", false),
            new Answer('C', "Una alergia al sol", false)
        });

        // --- CATEGORÍA: ADOPCIÓN (20 preguntas) ---
        allQuestions[20] = new Question("Adopción", "¿Qué documento se suele firmar al adoptar un animal en una protectora?", new Answer[]{
            new Answer('A', "Un contrato de alquiler", false),
            new Answer('B', "Un contrato de adopción", true),
            new Answer('C', "Una escritura de propiedad", false)
        });
        allQuestions[21] = new Question("Adopción", "¿Cuánto puede tardar un animal adoptado en adaptarse del todo a su nuevo hogar?", new Answer[]{
            new Answer('A', "Unas pocas horas", false),
            new Answer('B', "Nunca se adapta", false),
            new Answer('C', "Varias semanas o incluso meses", true)
        });
        allQuestions[22] = new Question("Adopción", "¿Qué suelen entregar muchas protectoras junto con el animal adoptado?", new Answer[]{
            new Answer('A', "El animal vacunado, desparasitado y con microchip", true),
            new Answer('B', "Un coche para transportarlo", false),
            new Answer('C', "Una tarjeta regalo", false)
        });
        allQuestions[23] = new Question("Adopción", "¿Qué debe hacer el adoptante si ya no puede cuidar al animal?", new Answer[]{
            new Answer('A', "Abandonarlo en el campo", false),
            new Answer('B', "Regalarlo a un desconocido", false),
            new Answer('C', "Ponerse en contacto con la protectora", true)
        });
        allQuestions[24] = new Question("Adopción", "¿Por qué muchas protectoras hacen una entrevista antes de adoptar?", new Answer[]{
            new Answer('A', "Para comprobar que el animal irá a un hogar adecuado", true),
            new Answer('B', "Para cobrar más dinero", false),
            new Answer('C', "Para elegir al adoptante por sorteo", false)
        });
        allQuestions[25] = new Question("Adopción", "¿Qué ventaja tiene adoptar un perro adulto?", new Answer[]{
            new Answer('A', "Siempre es más barato", false),
            new Answer('B', "Su carácter ya está definido y se sabe cómo es", true),
            new Answer('C', "No necesita paseos", false)
        });
        allQuestions[26] = new Question("Adopción", "¿En qué época del año suelen aumentar más los abandonos?", new Answer[]{
            new Answer('A', "Navidad", false),
            new Answer('B', "Primavera", false),
            new Answer('C', "Verano y final de verano", true)
        });
        allQuestions[27] = new Question("Adopción", "¿Qué es apadrinar a un animal?", new Answer[]{
            new Answer('A', "Aportar dinero para su cuidado sin llevárselo a casa", true),
            new Answer('B', "Llevárselo a casa para siempre", false),
            new Answer('C', "Ponerle un nombre nuevo", false)
        });
        allQuestions[28] = new Question("Adopción", "¿Qué gastos son habituales después de adoptar?", new Answer[]{
            new Answer('A', "Ninguno, todo es gratis", false),
            new Answer('B', "Veterinario, comida y vacunas", true),
            new Answer('C', "Solo juguetes", false)
        });
        allQuestions[29] = new Question("Adopción", "¿Qué debe hacer un dueño si su mascota se pierde?", new Answer[]{
            new Answer('A', "Esperar a que vuelva sola", false),
            new Answer('B', "Avisar a la protectora, al ayuntamiento y a veterinarios, usando el microchip", true),
            new Answer('C', "Comprar otro animal", false)
        });
        allQuestions[30] = new Question("Adopción", "¿Qué requisito suele pedir una protectora para poder adoptar?", new Answer[]{
            new Answer('A', "Tener más de 60 años", false),
            new Answer('B', "Vivir en una casa con jardín", false),
            new Answer('C', "Ser mayor de edad", true)
        });
        allQuestions[31] = new Question("Adopción", "¿Qué es un animal “senior” en adopción?", new Answer[]{
            new Answer('A', "Un animal de edad avanzada", true),
            new Answer('B', "Un animal de raza pura", false),
            new Answer('C', "Un animal que ya ha sido adoptado", false)
        });
        allQuestions[32] = new Question("Adopción", "¿Qué conviene preparar antes de que llegue el animal a casa?", new Answer[]{
            new Answer('A', "Nada, ya se verá", false),
            new Answer('B', "Cama, comida, comedero y una zona segura", true),
            new Answer('C', "Una fiesta de bienvenida", false)
        });
        allQuestions[33] = new Question("Adopción", "¿Qué es una adopción responsable?", new Answer[]{
            new Answer('A', "Adoptar por impulso", false),
            new Answer('B', "Adoptar solo para una temporada", false),
            new Answer('C', "Comprometerse a cuidar al animal durante toda su vida", true)
        });
        allQuestions[34] = new Question("Adopción", "¿Qué conviene hacer si ya tienes otros animales en casa?", new Answer[]{
            new Answer('A', "Hacer las presentaciones de forma gradual", true),
            new Answer('B', "Juntarlos todos de golpe", false),
            new Answer('C', "Encerrarlos juntos en una habitación", false)
        });
        allQuestions[35] = new Question("Adopción", "¿Por qué se dice que a los gatos negros les cuesta más ser adoptados?", new Answer[]{
            new Answer('A', "Porque son más caros", false),
            new Answer('B', "Por supersticiones y prejuicios", true),
            new Answer('C', "Porque son más agresivos", false)
        });
        allQuestions[36] = new Question("Adopción", "¿Qué es el seguimiento postadopción?", new Answer[]{
            new Answer('A', "Un impuesto anual", false),
            new Answer('B', "Un curso obligatorio", false),
            new Answer('C', "Que la protectora contacta para comprobar que el animal está bien", true)
        });
        allQuestions[37] = new Question("Adopción", "¿Dónde se pueden ver los animales disponibles para adopción?", new Answer[]{
            new Answer('A', "En la web, redes sociales y en el propio refugio", true),
            new Answer('B', "Solo en el periódico", false),
            new Answer('C', "Solo en tiendas de animales", false)
        });
        allQuestions[38] = new Question("Adopción", "¿Es buena idea regalar un animal por sorpresa a alguien?", new Answer[]{
            new Answer('A', "Sí, siempre es un regalo perfecto", false),
            new Answer('B', "No, adoptar debe ser una decisión meditada por quien lo va a cuidar", true),
            new Answer('C', "Sí, si es un cachorro", false)
        });
        allQuestions[39] = new Question("Adopción", "¿Cuántos años puede vivir un perro o gato, más o menos?", new Answer[]{
            new Answer('A', "Entre 1 y 2 años", false),
            new Answer('B', "Entre 3 y 5 años", false),
            new Answer('C', "Entre 10 y 20 años, por eso es un compromiso a largo plazo", true)
        });
    }

    public Question[] getRandomQuestions(String category, int amount) {
        int count = 0;
        for (Question q : allQuestions) {
            if (q.getCategory().equalsIgnoreCase(category)) {
                count++;
            }
        }

        Question[] categoryPool = new Question[count];
        int index = 0;
        for (Question q : allQuestions) {
            if (q.getCategory().equalsIgnoreCase(category)) {
                categoryPool[index++] = q;
            }
        }

        Random random = new Random();
        for (int i = categoryPool.length - 1; i > 0; i--) {
            int j = random.nextInt(i + 1);
            Question temp = categoryPool[i];
            categoryPool[i] = categoryPool[j];
            categoryPool[j] = temp;
        }

        int finalAmount = Math.min(amount, categoryPool.length);
        Question[] selected = new Question[finalAmount];
        for (int i = 0; i < finalAmount; i++) {
            selected[i] = categoryPool[i];
        }

        return selected;
    }
}

