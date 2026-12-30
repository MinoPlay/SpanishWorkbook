package io.github.minoplay.spanishworkbook.data

import io.github.minoplay.spanishworkbook.model.Category
import io.github.minoplay.spanishworkbook.model.VocabWord

object VocabularyData {

    val categories: List<Category> = listOf(
        Category(
            id = "essentials",
            titleEn = "Essentials & Greetings",
            titleEs = "Saludos y esenciales",
            description = "Everyday polite phrases and quick replies",
            iconName = "waving_hand",
            accentHex = 0xFFC65A2E,
        ),
        Category(
            id = "food",
            titleEn = "Food & Drinks",
            titleEs = "Comida y bebida",
            description = "Menus, street food, cafés, and groceries",
            iconName = "restaurant",
            accentHex = 0xFFD97706,
        ),
        Category(
            id = "travel",
            titleEn = "Travel & Directions",
            titleEs = "Viajes y direcciones",
            description = "Getting around, buses, airports, and places",
            iconName = "flight",
            accentHex = 0xFF0F766E,
        ),
        Category(
            id = "home",
            titleEn = "Daily Routine & Home",
            titleEs = "Rutina y casa",
            description = "Around the house and everyday objects",
            iconName = "home",
            accentHex = 0xFF2563EB,
        ),
        Category(
            id = "time",
            titleEn = "Numbers & Time",
            titleEs = "Números y tiempo",
            description = "Scheduling, dates, prices, and time words",
            iconName = "schedule",
            accentHex = 0xFF7C3AED,
        ),
        Category(
            id = "work",
            titleEn = "Work & Tech",
            titleEs = "Trabajo y tecnología",
            description = "Devices, meetings, and everyday work terms",
            iconName = "laptop",
            accentHex = 0xFF334155,
        ),
        Category(
            id = "people",
            titleEn = "People & Family",
            titleEs = "Personas y familia",
            description = "Talking about friends, family, and feelings",
            iconName = "groups",
            accentHex = 0xFFDB2777,
        ),
        Category(
            id = "verbs",
            titleEn = "Useful Verbs",
            titleEs = "Verbos útiles",
            description = "High-frequency action words for conversation",
            iconName = "bolt",
            accentHex = 0xFF15803D,
        ),
        Category(
            id = "mexican_expressions",
            titleEn = "Mexican Expressions",
            titleEs = "Modismos mexicanos",
            description = "Everyday polite & casual phrases heard in Mexico",
            iconName = "chat",
            accentHex = 0xFF047857,
        ),
    )

    val words: List<VocabWord> = listOf(
        // Essentials & Greetings
        VocabWord("ess_01", "essentials", "¿Cómo estás?", "How are you?", "KOH-moh ehs-TAHS", "Hola, ¿cómo estás hoy?", "Hi, how are you today?", "Phrase"),
        VocabWord("ess_02", "essentials", "Buenos días", "Good morning", "BWEH-nohs DEE-ahs", "Buenos días, ¿un café?", "Good morning, a coffee?", "Phrase"),
        VocabWord("ess_03", "essentials", "Buenas tardes", "Good afternoon", "BWEH-nahs TAR-dehs", "Buenas tardes, pase adelante.", "Good afternoon, come on in.", "Phrase"),
        VocabWord("ess_04", "essentials", "Buenas noches", "Good evening / Good night", "BWEH-nahs NOH-chehs", "Buenas noches, que descanses.", "Good night, sleep well.", "Phrase"),
        VocabWord("ess_05", "essentials", "Mucho gusto", "Nice to meet you", "MOO-choh GOOS-toh", "Soy Mateo, mucho gusto.", "I'm Mateo, nice to meet you.", "Phrase"),
        VocabWord("ess_06", "essentials", "¿Qué tal?", "How's it going?", "keh tahl", "¿Qué tal tu semana?", "How's your week going?", "Phrase"),
        VocabWord("ess_07", "essentials", "Por favor", "Please", "pohr fah-BOHR", "Un vaso de agua, por favor.", "A glass of water, please.", "Phrase"),
        VocabWord("ess_08", "essentials", "Muchas gracias", "Thank you very much", "MOO-chahs GRAH-syahs", "Muchas gracias por tu ayuda.", "Thank you very much for your help.", "Phrase"),
        VocabWord("ess_09", "essentials", "De nada", "You're welcome", "deh NAH-dah", "De nada, cuando quieras.", "You're welcome, anytime.", "Phrase"),
        VocabWord("ess_10", "essentials", "Con permiso", "Excuse me (passing by)", "kohn pehr-MEE-soh", "Con permiso, voy a pasar.", "Excuse me, I'm coming through.", "Phrase", "Very common in Mexico when moving past someone or leaving a table."),
        VocabWord("ess_11", "essentials", "Disculpa", "Excuse me / Sorry", "dees-KOOL-pah", "Disculpa, ¿tienes la hora?", "Excuse me, do you have the time?", "Phrase"),
        VocabWord("ess_12", "essentials", "Lo siento", "I'm sorry", "loh SYEHN-toh", "Lo siento, llegué tarde.", "I'm sorry, I arrived late.", "Phrase"),
        VocabWord("ess_13", "essentials", "No entiendo", "I don't understand", "noh ehn-TYEHN-doh", "No entiendo esa palabra.", "I don't understand that word.", "Phrase"),
        VocabWord("ess_14", "essentials", "Más despacio", "More slowly", "mahs dehs-PAH-syoh", "¿Puedes hablar más despacio?", "Can you speak more slowly?", "Phrase"),
        VocabWord("ess_15", "essentials", "Claro que sí", "Of course", "KLAH-roh keh see", "¿Me ayudas? Claro que sí.", "Can you help me? Of course.", "Phrase"),
        VocabWord("ess_16", "essentials", "Ahorita", "Right now / In a bit", "ah-oh-REE-tah", "Ahorita llego a tu casa.", "I'll be at your place shortly.", "Adverb", "Iconic Mexican Spanish word; can mean right now, soon, or later depending on context."),
        VocabWord("ess_17", "essentials", "Nos vemos", "See you later", "nohs BEH-mohs", "Nos vemos mañana temprano.", "See you tomorrow morning.", "Phrase"),
        VocabWord("ess_18", "essentials", "Ustedes", "You all (plural)", "oos-TEH-dehs", "¿Ustedes quieren agua?", "Do you all want water?", "Pronoun", "Always used in Mexico instead of Spain's 'vosotros'."),

        // Food & Drinks
        VocabWord("food_01", "food", "El desayuno", "Breakfast", "ehl deh-sah-YOO-noh", "El desayuno está listo.", "Breakfast is ready.", "Noun"),
        VocabWord("food_02", "food", "El almuerzo", "Lunch", "ehl ahl-MWEHR-soh", "¿Dónde vamos para el almuerzo?", "Where are we going for lunch?", "Noun"),
        VocabWord("food_03", "food", "La cena", "Dinner", "lah SEH-nah", "Preparamos tacos para la cena.", "We made tacos for dinner.", "Noun"),
        VocabWord("food_04", "food", "La cuenta", "The check / bill", "lah KWEHN-tah", "La cuenta, por favor.", "The check, please.", "Noun"),
        VocabWord("food_05", "food", "La propina", "The tip", "lah proh-PEE-nah", "¿La propina está incluida?", "Is the tip included?", "Noun"),
        VocabWord("food_06", "food", "El mesero", "Waiter", "ehl meh-SEH-roh", "El mesero fue muy amable.", "The waiter was very kind.", "Noun", "In Spain this is 'el camarero'."),
        VocabWord("food_07", "food", "El jugo", "Juice", "ehl HOO-goh", "Quiero un jugo de naranja.", "I want an orange juice.", "Noun", "In Spain this is 'el zumo'."),
        VocabWord("food_08", "food", "La papa", "Potato", "lah PAH-pah", "Me gustan las papas fritas.", "I like french fries.", "Noun", "In Spain this is 'la patata'."),
        VocabWord("food_09", "food", "El aguacate", "Avocado", "ehl ah-gwah-KAH-teh", "Ponle aguacate a la tostada.", "Put avocado on the toast.", "Noun", "Standard in Mexico (comes from Nahuatl 'āhuacatl')."),
        VocabWord("food_10", "food", "El frijol", "Bean", "ehl free-HOHL", "El arroz con frijoles sabe rico.", "The rice and beans taste great.", "Noun", "In Spain usually 'la judía' or 'la alubia'."),
        VocabWord("food_11", "food", "Picante", "Spicy", "pee-KAHN-teh", "Esta salsa está muy picante.", "This sauce is very spicy.", "Adjective"),
        VocabWord("food_12", "food", "Rico", "Delicious / Tasty", "REE-koh", "¡La comida está riquísima!", "The food is super delicious!", "Adjective", "Very common in Mexico to say food tastes great."),
        VocabWord("food_13", "food", "La servilleta", "Napkin", "lah sehr-bee-YEH-tah", "¿Me pasas una servilleta?", "Can you pass me a napkin?", "Noun"),
        VocabWord("food_14", "food", "Para llevar", "To go / takeout", "PAH-rah yeh-BAHR", "Dos cafés para llevar, por favor.", "Two coffees to go, please.", "Phrase"),
        VocabWord("food_15", "food", "Sin hielo", "Without ice", "seen YEH-loh", "Un agua con gas sin hielo.", "A sparkling water without ice.", "Phrase"),
        VocabWord("food_16", "food", "La panadería", "Bakery", "lah pah-nah-deh-REE-ah", "Voy a la panadería por pan dulce.", "I'm going to the bakery for sweet bread.", "Noun"),
        VocabWord("food_17", "food", "El agua", "Water", "ehl AH-gwah", "Necesito tomar más agua.", "I need to drink more water.", "Noun"),
        VocabWord("food_18", "food", "La fruta", "Fruit", "lah FROO-tah", "Compramos fruta fresca en el mercado.", "We bought fresh fruit at the market.", "Noun"),
        VocabWord("food_19", "food", "El menú", "Menu", "ehl meh-NOO", "¿Nos trae el menú, por favor?", "Could you bring us the menu, please?", "Noun"),
        VocabWord("food_20", "food", "El pollo", "Chicken", "ehl POH-yoh", "El pollo asado es mi favorito.", "Roast chicken is my favorite.", "Noun"),

        // Travel & Directions
        VocabWord("trv_01", "travel", "El carro", "Car", "ehl KAH-rroh", "Dejamos el carro en la esquina.", "We left the car on the corner.", "Noun", "Everyday Mexican Spanish (also 'el coche' in central Mexico)."),
        VocabWord("trv_02", "travel", "El boleto", "Ticket", "ehl boh-LEH-toh", "Compré el boleto de avión ayer.", "I bought the plane ticket yesterday.", "Noun", "In Spain usually 'el billete' or 'la entrada'."),
        VocabWord("trv_03", "travel", "El camión", "Bus", "ehl kah-MYOHN", "El camión pasa cada diez minutos.", "The bus comes every ten minutes.", "Noun", "In Mexico 'camión' means city or intercity bus (not only a truck)."),
        VocabWord("trv_04", "travel", "La maleta", "Suitcase", "lah mah-LEH-tah", "Mi maleta pesa veinte kilos.", "My suitcase weighs twenty kilos.", "Noun"),
        VocabWord("trv_05", "travel", "El pasaporte", "Passport", "ehl pah-sah-POHR-teh", "No olvides tu pasaporte.", "Don't forget your passport.", "Noun"),
        VocabWord("trv_06", "travel", "La esquina", "Street corner", "lah ehs-KEE-nah", "Dobla a la derecha en la esquina.", "Turn right at the corner.", "Noun"),
        VocabWord("trv_07", "travel", "A la derecha", "To the right", "ah lah deh-REH-chah", "El banco está a la derecha.", "The bank is on the right.", "Phrase"),
        VocabWord("trv_08", "travel", "A la izquierda", "To the left", "ah lah ees-KYEHR-dah", "Sigue y gira a la izquierda.", "Keep going and turn left.", "Phrase"),
        VocabWord("trv_09", "travel", "Derecho", "Straight ahead", "deh-REH-choh", "Camina tres cuadras derecho.", "Walk three blocks straight ahead.", "Adverb", "In Spain 'todo recto' is more common."),
        VocabWord("trv_10", "travel", "La cuadra", "City block", "lah KWAH-drah", "El parque está a dos cuadras.", "The park is two blocks away.", "Noun", "Standard in Mexico for giving walking directions."),
        VocabWord("trv_11", "travel", "Cerca", "Near / close", "SEHR-kah", "La estación está muy cerca.", "The station is very close.", "Adverb"),
        VocabWord("trv_12", "travel", "Lejos", "Far", "LEH-hohs", "¿El aeropuerto queda lejos?", "Is the airport far?", "Adverb"),
        VocabWord("trv_13", "travel", "El aeropuerto", "Airport", "ehl ah-eh-roh-PWEHR-toh", "Salimos temprano al aeropuerto.", "We left early for the airport.", "Noun"),
        VocabWord("trv_14", "travel", "La parada", "Stop (bus/transit)", "lah pah-RAH-dah", "Me bajo en la próxima parada.", "I'm getting off at the next stop.", "Noun"),
        VocabWord("trv_15", "travel", "El mapa", "Map", "ehl MAH-pah", "Mira el mapa en tu celular.", "Look at the map on your phone.", "Noun"),
        VocabWord("trv_16", "travel", "La salida", "Exit", "lah sah-LEE-dah", "La salida está al fondo.", "The exit is at the back.", "Noun"),
        VocabWord("trv_17", "travel", "La entrada", "Entrance", "lah ehn-TRAH-dah", "Nos encontramos en la entrada.", "Let's meet at the entrance.", "Noun"),
        VocabWord("trv_18", "travel", "El barrio", "Neighborhood", "ehl BAH-rryoh", "Es un barrio muy tranquilo.", "It's a very quiet neighborhood.", "Noun"),

        // Daily Routine & Home
        VocabWord("hom_01", "home", "La llave", "Key", "lah YAH-beh", "No encuentro la llave de la casa.", "I can't find the house key.", "Noun"),
        VocabWord("hom_02", "home", "El cuarto", "Bedroom / room", "ehl KWAR-toh", "Mi cuarto tiene mucha luz.", "My room gets a lot of light.", "Noun"),
        VocabWord("hom_03", "home", "La cocina", "Kitchen", "lah koh-SEE-nah", "Estamos platicando en la cocina.", "We're chatting in the kitchen.", "Noun"),
        VocabWord("hom_04", "home", "El baño", "Bathroom", "ehl BAH-nyoh", "¿Dónde queda el baño?", "Where is the bathroom?", "Noun"),
        VocabWord("hom_05", "home", "La ventana", "Window", "lah behn-TAH-nah", "Abre la ventana, hace calor.", "Open the window, it's hot.", "Noun"),
        VocabWord("hom_06", "home", "La cama", "Bed", "lah KAH-mah", "Voy a tender la cama.", "I'm going to make the bed.", "Noun"),
        VocabWord("hom_07", "home", "La mesa", "Table", "lah MEH-sah", "Pon los platos en la mesa.", "Put the plates on the table.", "Noun"),
        VocabWord("hom_08", "home", "La silla", "Chair", "lah SEE-yah", "Esa silla está cómoda.", "That chair is comfortable.", "Noun"),
        VocabWord("hom_09", "home", "La ropa", "Clothes", "lah ROH-pah", "Tengo que doblar la ropa.", "I have to fold the clothes.", "Noun"),
        VocabWord("hom_10", "home", "El supermercado", "Supermarket", "ehl soo-pehr-mehr-KAH-doh", "Paso al supermercado después.", "I'll stop by the supermarket later.", "Noun"),
        VocabWord("hom_11", "home", "La tienda", "Store / shop", "lah TYEHN-dah", "La tienda de la esquina ya abrió.", "The corner store is open now.", "Noun"),
        VocabWord("hom_12", "home", "El refrigerador", "Refrigerator", "ehl reh-free-heh-rah-DOHR", "La leche está en el refrigerador.", "The milk is in the fridge.", "Noun", "Commonly shortened to 'el refri' in Mexico."),
        VocabWord("hom_13", "home", "La ducha", "Shower", "lah DOO-chah", "Tomo una ducha fría por la mañana.", "I take a cold shower in the morning.", "Noun"),
        VocabWord("hom_14", "home", "La basura", "Trash", "lah bah-SOO-rah", "Hay que sacar la basura hoy.", "We need to take out the trash today.", "Noun"),
        VocabWord("hom_15", "home", "Limpiar", "To clean", "leem-PYAHR", "El sábado vamos a limpiar la sala.", "On Saturday we'll clean the living room.", "Verb"),
        VocabWord("hom_16", "home", "Descansar", "To rest", "dehs-kahn-SAHR", "Necesito descansar un rato.", "I need to rest for a while.", "Verb"),

        // Numbers & Time
        VocabWord("tim_01", "time", "Hoy", "Today", "oy", "Hoy hace muy buen tiempo.", "The weather is really nice today.", "Adverb"),
        VocabWord("tim_02", "time", "Mañana", "Tomorrow / morning", "mah-NYAH-nah", "Mañana salimos a correr.", "Tomorrow we're going for a run.", "Adverb"),
        VocabWord("tim_03", "time", "Ayer", "Yesterday", "ah-YEHR", "Ayer vi una película excelente.", "Yesterday I watched a great movie.", "Adverb"),
        VocabWord("tim_04", "time", "Ahora", "Now", "ah-OH-rah", "Ahora mismo te lo envío.", "I'll send it to you right now.", "Adverb"),
        VocabWord("tim_05", "time", "Después", "Later / after", "dehs-PWEHS", "Hablamos después de la cena.", "Let's talk after dinner.", "Adverb"),
        VocabWord("tim_06", "time", "Temprano", "Early", "tehm-PRAH-noh", "Me levanto temprano todos los días.", "I wake up early every day.", "Adverb"),
        VocabWord("tim_07", "time", "Tarde", "Late / afternoon", "TAR-deh", "Perdón, se me hizo tarde.", "Sorry, I'm running late.", "Adverb"),
        VocabWord("tim_08", "time", "La semana", "Week", "lah seh-MAH-nah", "La próxima semana tengo vacaciones.", "Next week I'm on vacation.", "Noun"),
        VocabWord("tim_09", "time", "El mes", "Month", "ehl mehs", "Este mes pasa volando.", "This month is flying by.", "Noun"),
        VocabWord("tim_10", "time", "El año", "Year", "ehl AH-nyoh", "El año pasado viajé a Colombia.", "Last year I traveled to Colombia.", "Noun"),
        VocabWord("tim_11", "time", "La hora", "Hour / time", "lah OH-rah", "¿A qué hora nos vemos?", "What time are we meeting?", "Noun"),
        VocabWord("tim_12", "time", "Media hora", "Half an hour", "MEH-dyah OH-rah", "Llego en media hora.", "I'll arrive in half an hour.", "Phrase"),
        VocabWord("tim_13", "time", "¿Cuánto cuesta?", "How much does it cost?", "KWAHN-toh KWEHS-tah", "¿Cuánto cuesta este sombrero?", "How much does this hat cost?", "Phrase"),
        VocabWord("tim_14", "time", "Cien", "One hundred", "syehn", "Son cien pesos en total.", "It's one hundred pesos in total.", "Number"),
        VocabWord("tim_15", "time", "Mil", "One thousand", "meel", "Caminamos más de mil pasos.", "We walked over a thousand steps.", "Number"),
        VocabWord("tim_16", "time", "Todos los días", "Every day", "TOH-dohs lohs DEE-ahs", "Practico español todos los días.", "I practice Spanish every day.", "Phrase"),
        VocabWord("tim_17", "time", "A veces", "Sometimes", "ah BEH-sehs", "A veces estudio en la tarde.", "Sometimes I study in the afternoon.", "Phrase"),
        VocabWord("tim_18", "time", "Siempre", "Always", "SYEHM-preh", "Siempre llevo una botella de agua.", "I always carry a water bottle.", "Adverb"),

        // Work & Tech
        VocabWord("wrk_01", "work", "El celular", "Cell phone", "ehl seh-loo-LAHR", "Se me acabó la batería del celular.", "My phone battery died.", "Noun", "In Spain this is 'el móvil'."),
        VocabWord("wrk_02", "work", "La computadora", "Computer", "lah kohm-poo-tah-DOH-rah", "Trabajo todo el día en la computadora.", "I work on the computer all day.", "Noun", "Often shortened to 'la compu' in casual Mexican Spanish."),
        VocabWord("wrk_03", "work", "La pantalla", "Screen", "lah pahn-TAH-yah", "La pantalla está muy brillante.", "The screen is very bright.", "Noun"),
        VocabWord("wrk_04", "work", "El cargador", "Charger", "ehl kahr-gah-DOHR", "¿Me prestas tu cargador?", "Can I borrow your charger?", "Noun"),
        VocabWord("wrk_05", "work", "La contraseña", "Password", "lah kohn-trah-SEH-nyah", "Olvidé mi contraseña otra vez.", "I forgot my password again.", "Noun"),
        VocabWord("wrk_06", "work", "El correo", "Email", "ehl koh-RREH-oh", "Te mandé el correo hace un minuto.", "I sent you the email a minute ago.", "Noun"),
        VocabWord("wrk_07", "work", "La reunión", "Meeting", "lah reh-oo-NYOHN", "Tengo una reunión a las diez.", "I have a meeting at ten.", "Noun"),
        VocabWord("wrk_08", "work", "El proyecto", "Project", "ehl proh-YEHK-toh", "El proyecto va muy bien.", "The project is going very well.", "Noun"),
        VocabWord("wrk_09", "work", "El equipo", "Team", "ehl eh-KEE-poh", "Nuestro equipo trabaja rápido.", "Our team works fast.", "Noun"),
        VocabWord("wrk_10", "work", "La oficina", "Office", "lah oh-fee-SEE-nah", "Mañana voy a la oficina.", "Tomorrow I'm going to the office.", "Noun"),
        VocabWord("wrk_11", "work", "El horario", "Schedule", "ehl oh-RAH-ryoh", "Mi horario es muy flexible.", "My schedule is very flexible.", "Noun"),
        VocabWord("wrk_12", "work", "La duda", "Question / doubt", "lah DOO-dah", "Avísame si tienes alguna duda.", "Let me know if you have any questions.", "Noun"),
        VocabWord("wrk_13", "work", "Descargar", "To download", "dehs-kahr-GAHR", "Puedes descargar el archivo aquí.", "You can download the file here.", "Verb"),
        VocabWord("wrk_14", "work", "Enviar / Mandar", "To send", "ehn-BYAHR / mahn-DAHR", "Mándame un mensaje cuando llegues.", "Send me a message when you arrive.", "Verb"),
        VocabWord("wrk_15", "work", "El archivo", "File", "ehl ahr-CHEE-boh", "Guarda el archivo antes de salir.", "Save the file before closing.", "Noun"),
        VocabWord("wrk_16", "work", "El mensaje", "Message", "ehl mehn-SAH-heh", "Acabo de leer tu mensaje.", "I just read your message.", "Noun"),

        // People & Family
        VocabWord("ppl_01", "people", "La familia", "Family", "lah fah-MEE-lyah", "Mi familia vive cerca del mar.", "My family lives near the ocean.", "Noun"),
        VocabWord("ppl_02", "people", "El amigo / La amiga", "Friend", "ehl ah-MEE-goh", "Voy al cine con una amiga.", "I'm going to the movies with a friend.", "Noun"),
        VocabWord("ppl_03", "people", "El hermano / La hermana", "Brother / Sister", "ehl ehr-MAH-noh", "Mi hermana menor estudia música.", "My younger sister studies music.", "Noun"),
        VocabWord("ppl_04", "people", "Los papás", "Parents", "lohs pah-PAHS", "Visitamos a mis papás el domingo.", "We're visiting my parents on Sunday.", "Noun"),
        VocabWord("ppl_05", "people", "La pareja", "Partner", "lah pah-REH-hah", "Cocinamos juntos con mi pareja.", "I cook together with my partner.", "Noun"),
        VocabWord("ppl_06", "people", "El vecino / La vecina", "Neighbor", "ehl beh-SEE-noh", "Mi vecina siempre saluda.", "My neighbor always says hello.", "Noun"),
        VocabWord("ppl_07", "people", "Amable", "Kind / polite", "ah-MAH-bleh", "La gente aquí es muy amable.", "People here are very kind.", "Adjective"),
        VocabWord("ppl_08", "people", "Feliz / Contento", "Happy", "feh-LEES", "Estoy muy contento de verte.", "I'm really happy to see you.", "Adjective"),
        VocabWord("ppl_09", "people", "Cansado", "Tired", "kahn-SAH-doh", "Estoy un poco cansado hoy.", "I'm a little tired today.", "Adjective"),
        VocabWord("ppl_10", "people", "Ocupado", "Busy", "oh-koo-PAH-doh", "Hoy estuve bastante ocupado.", "Today I was pretty busy.", "Adjective"),
        VocabWord("ppl_11", "people", "Listo", "Ready / clever", "LEES-toh", "¿Ya estás listo para salir?", "Are you ready to head out?", "Adjective"),
        VocabWord("ppl_12", "people", "Emocionado", "Excited", "eh-moh-syoh-NAH-doh", "Estoy emocionado por el viaje.", "I'm excited about the trip.", "Adjective"),
        VocabWord("ppl_13", "people", "Tranquilo", "Calm / relaxed", "trahn-KEE-loh", "Todo va a salir bien, tranquilo.", "Everything will be fine, relax.", "Adjective"),
        VocabWord("ppl_14", "people", "Platicar", "To chat", "plah-tee-KAHR", "Me encanta platicar contigo.", "I love chatting with you.", "Verb", "The everyday Mexican Spanish word for having a chat."),
        VocabWord("ppl_15", "people", "El nombre", "Name", "ehl NOHM-breh", "¿Cuál es tu nombre completo?", "What is your full name?", "Noun"),
        VocabWord("ppl_16", "people", "La gente", "People", "lah HEHN-teh", "Hay mucha gente en la plaza.", "There are a lot of people in the square.", "Noun"),

        // Useful Verbs
        VocabWord("vrb_01", "verbs", "Querer", "To want", "keh-REHR", "Quiero aprender español rápido.", "I want to learn Spanish fast.", "Verb"),
        VocabWord("vrb_02", "verbs", "Poder", "To be able to / can", "poh-DEHR", "¿Puedes repetir eso?", "Can you repeat that?", "Verb"),
        VocabWord("vrb_03", "verbs", "Necesitar", "To need", "neh-seh-see-TAHR", "Necesito practicar todos los días.", "I need to practice every day.", "Verb"),
        VocabWord("vrb_04", "verbs", "Tener", "To have", "teh-NEHR", "Tengo ganas de viajar.", "I feel like traveling.", "Verb"),
        VocabWord("vrb_05", "verbs", "Hacer", "To do / to make", "ah-SEHR", "¿Qué planes tienes que hacer?", "What plans do you have to do?", "Verb"),
        VocabWord("vrb_06", "verbs", "Ir", "To go", "eer", "Vamos al parque un rato.", "Let's go to the park for a bit.", "Verb"),
        VocabWord("vrb_07", "verbs", "Venir", "To come", "beh-NEER", "¿Puedes venir el viernes?", "Can you come on Friday?", "Verb"),
        VocabWord("vrb_08", "verbs", "Saber", "To know (a fact / skill)", "sah-BEHR", "No sé dónde dejé mis lentes.", "I don't know where I left my glasses.", "Verb"),
        VocabWord("vrb_09", "verbs", "Conocer", "To know (a person / place)", "koh-noh-SEHR", "Quiero conocer Oaxaca algún día.", "I want to visit Oaxaca someday.", "Verb"),
        VocabWord("vrb_10", "verbs", "Entender", "To understand", "ehn-tehn-DEHR", "Ahora entiendo mucho mejor.", "Now I understand much better.", "Verb"),
        VocabWord("vrb_11", "verbs", "Escuchar", "To listen", "ehs-koo-CHAHR", "Escucha la pronunciación con calma.", "Listen to the pronunciation carefully.", "Verb"),
        VocabWord("vrb_12", "verbs", "Hablar", "To speak / talk", "ah-BLAHR", "Hablas español muy bien.", "You speak Spanish very well.", "Verb"),
        VocabWord("vrb_13", "verbs", "Preguntar", "To ask (a question)", "preh-goon-TAHR", "No dudes en preguntar.", "Don't hesitate to ask.", "Verb"),
        VocabWord("vrb_14", "verbs", "Ayudar", "To help", "ah-yoo-DAHR", "Gracias por ayudarme hoy.", "Thanks for helping me today.", "Verb"),
        VocabWord("vrb_15", "verbs", "Buscar", "To look for", "boos-KAHR", "Estoy buscando una farmacia.", "I'm looking for a pharmacy.", "Verb"),
        VocabWord("vrb_16", "verbs", "Encontrar", "To find", "ehn-kohn-TRAHR", "Por fin encontré la dirección.", "I finally found the address.", "Verb"),
        VocabWord("vrb_17", "verbs", "Comprar", "To buy", "kohm-PRAHR", "Voy a comprar café en grano.", "I'm going to buy coffee beans.", "Verb"),
        VocabWord("vrb_18", "verbs", "Pagar", "To pay", "pah-GAHR", "¿Puedo pagar con tarjeta?", "Can I pay by card?", "Verb"),
        VocabWord("vrb_19", "verbs", "Llevar", "To take / wear / carry", "yeh-BAHR", "Lleva una chamarra por si llueve.", "Bring a jacket in case it rains.", "Verb", "'Chamarra' is the Mexican word for jacket."),
        VocabWord("vrb_20", "verbs", "Empezar", "To start / begin", "ehm-peh-SAHR", "Vamos a empezar la práctica.", "Let's start the practice.", "Verb"),

        // Mexican Expressions (Modismos mexicanos)
        VocabWord("mex_01", "mexican_expressions", "¿Mande?", "Pardon? / Yes?", "MAHN-deh", "¿Mande? No te escuché bien.", "Pardon? I didn't hear you clearly.", "Phrase", "Very polite and distinctively Mexican reply when someone calls you or you want them to repeat."),
        VocabWord("mex_02", "mexican_expressions", "¿Qué onda?", "What's up?", "keh OHN-dah", "¡Hola! ¿Qué onda? ¿Cómo va todo?", "Hey! What's up? How's everything going?", "Phrase", "The classic casual Mexican greeting among friends."),
        VocabWord("mex_03", "mexican_expressions", "Órale", "Alright / Wow / Come on", "OH-rah-leh", "¡Órale, qué buena idea!", "Awesome, what a great idea!", "Expression", "All-purpose Mexican expression showing agreement, surprise, or encouragement."),
        VocabWord("mex_04", "mexican_expressions", "Chido", "Cool / Awesome", "CHEE-doh", "Tu celular nuevo está muy chido.", "Your new phone is really cool.", "Adjective", "Very popular casual Mexican Spanish word for 'cool'."),
        VocabWord("mex_05", "mexican_expressions", "Sale", "Sounds good / Deal", "SAH-leh", "Nos vemos a las seis. ¡Sale!", "See you at six. Sounds good!", "Expression", "Used constantly in Mexico to confirm plans or say OK."),
        VocabWord("mex_06", "mexican_expressions", "Buen provecho", "Enjoy your meal", "bwehn proh-BEH-choh", "Buen provecho, que disfruten la cena.", "Enjoy your meal, have a great dinner.", "Phrase", "Polite to say when entering a restaurant or passing anyone eating."),
        VocabWord("mex_07", "mexican_expressions", "Al rato", "Later / In a while", "ahl RRAH-toh", "Al rato te mando el mensaje.", "I'll send you the message later.", "Phrase", "Everyday Mexican way to say 'later today'."),
        VocabWord("mex_08", "mexican_expressions", "Ni modo", "Oh well / Too bad", "nee MOH-doh", "Se canceló el plan, ni modo.", "The plan got canceled, oh well.", "Phrase", "Classic Mexican phrase meaning 'nothing we can do about it'."),
        VocabWord("mex_09", "mexican_expressions", "Ándale", "Come on / Right on", "AHN-dah-leh", "¡Ándale, ya vamos tarde!", "Come on, we're already running late!", "Expression", "Encourages someone to hurry, or means 'exactly / there you go!'."),
        VocabWord("mex_10", "mexican_expressions", "Echar la mano", "To lend a hand", "eh-CHAHR lah MAH-noh", "¿Me echas la mano con estas bolsas?", "Can you give me a hand with these bags?", "Phrase", "Friendly Mexican idiom for helping someone out."),
        VocabWord("mex_11", "mexican_expressions", "¡No manches!", "No way! / Come on!", "noh MAHN-chehs", "¡No manches, qué rápido pasó el año!", "No way, the year went by so fast!", "Expression", "Polite, family-friendly expression of disbelief or surprise."),
        VocabWord("mex_12", "mexican_expressions", "Qué padre", "How cool!", "keh PAH-dreh", "¡Qué padre que fuiste a Guadalajara!", "How cool that you went to Guadalajara!", "Phrase", "'Padre' means 'cool/great' in Mexican Spanish."),
        VocabWord("mex_13", "mexican_expressions", "¿Cómo ves?", "What do you think?", "KOH-moh behs", "Pedimos tacos, ¿cómo ves?", "Let's order tacos, what do you think?", "Phrase", "Natural Mexican way to ask for someone's opinion."),
        VocabWord("mex_14", "mexican_expressions", "Me late", "I'm down / Sounds good", "meh LAH-teh", "Sí me late ir al cine hoy.", "Yeah, I'm down to go to the movies today.", "Phrase", "Literally 'it beats for me' — means 'I like that idea'."),
        VocabWord("mex_15", "mexican_expressions", "Qué pena", "How embarrassing / Excuse me", "keh PEH-nah", "Qué pena llegar tan tarde.", "I'm so embarrassed to arrive so late.", "Phrase", "In Mexico 'pena' usually means shyness or embarrassment rather than sadness."),
        VocabWord("mex_16", "mexican_expressions", "Pasarla bien", "To have a good time", "pah-SAHR-lah byehn", "Espero que la pases muy bien.", "I hope you have a great time.", "Phrase", "Very common farewell or wish for a trip or weekend."),
        VocabWord("mex_17", "mexican_expressions", "El depa", "Apartment", "ehl DEH-pah", "Renté un depa cerca del parque.", "I rented an apartment near the park.", "Noun", "Short for 'el departamento' in everyday Mexican speech."),
        VocabWord("mex_18", "mexican_expressions", "La lana", "Money (slang)", "lah LAH-nah", "No traigo mucha lana hoy.", "I don't have much cash on me today.", "Noun", "Casual Mexican slang for money."),
    )

    fun wordsForCategory(categoryId: String): List<VocabWord> =
        words.filter { it.categoryId == categoryId }

    fun categoryById(categoryId: String): Category? =
        categories.firstOrNull { it.id == categoryId }

    /**
     * Generates 4 multiple-choice options including [target], preferring distractors
     * from the same category before falling back to the full vocabulary.
     */
    fun buildQuizOptions(
        target: VocabWord,
        pool: List<VocabWord> = words,
        randomSeed: Int? = null,
    ): List<VocabWord> {
        val rng = if (randomSeed != null) kotlin.random.Random(randomSeed) else kotlin.random.Random.Default
        val sameCategory = pool.filter { it.id != target.id && it.categoryId == target.categoryId }.shuffled(rng)
        val others = pool.filter { it.id != target.id && it.categoryId != target.categoryId }.shuffled(rng)
        val distractors = (sameCategory + others)
            .distinctBy { it.english.lowercase() }
            .filter { !it.english.equals(target.english, ignoreCase = true) }
            .take(3)
        return (listOf(target) + distractors).shuffled(rng)
    }
}
