package com.example.data

import com.example.ui.theme.EarthLand
import com.example.ui.theme.EarthOcean
import com.example.ui.theme.JupiterColor
import com.example.ui.theme.MarsColor
import com.example.ui.theme.MercuryColor
import com.example.ui.theme.NebulaMint
import com.example.ui.theme.NeptuneColor
import com.example.ui.theme.OrbitViolet
import com.example.ui.theme.SaturnColor
import com.example.ui.theme.SolarCoral
import com.example.ui.theme.StarlightGold
import com.example.ui.theme.SunCore
import com.example.ui.theme.SunGlow
import com.example.ui.theme.UranusColor
import com.example.ui.theme.VenusColor

object SolarSystemCatalog {

    val bodies: List<CelestialBody> = listOf(
        CelestialBody(
            id = "sun",
            orderLabel = "STAR",
            orderIndex = 0,
            name = "The Sun",
            nickname = "Our Giant Golden Star",
            type = BodyType.STAR,
            accentColor = SunGlow,
            secondaryColor = SunCore,
            glowColor = StarlightGold,
            earthSizeRatio = 109f,
            earthSizeLabel = "109× wider than Earth!",
            moonsCount = "8 orbiting planets",
            temperature = "5,500 °C surface",
            dayLength = "25 Earth days to spin",
            distanceFromSun = "Center of the Solar System",
            helloLine = "Hi there! I'm the Sun! I light up your daytime and keep all the planets warm and dancing around me!",
            quickTeaser = "The giant glowing star that keeps our whole solar system warm.",
            storyParagraphs = listOf(
                "At the very center of our solar system shines the Sun, a massive ball of glowing hot gas.",
                "Even though it looks small from Earth, more than one million Earths could fit inside the Sun!",
                "Its gravity works like an invisible hug, gently holding all eight planets in their looping orbits."
            ),
            funFacts = listOf(
                FunFact(
                    id = "sun_f1",
                    title = "8-Minute Sunlight Trip",
                    text = "Sunlight zooms across space and takes about 8 minutes to reach your eyes on Earth!",
                    spokenText = "Fun fact! Sunlight zooms across space and takes about 8 minutes to reach your eyes on Earth!"
                ),
                FunFact(
                    id = "sun_f2",
                    title = "Super Heavy Star",
                    text = "The Sun holds almost all the weight in our entire solar system—over 99 percent!",
                    spokenText = "Fun fact! The Sun holds over 99 percent of all the weight in our entire solar system!"
                ),
                FunFact(
                    id = "sun_f3",
                    title = "Always Glowing",
                    text = "Deep inside the Sun, tiny hydrogen bits join together to make warm golden light every second.",
                    spokenText = "Fun fact! Deep inside the Sun, hydrogen turns into helium and makes glowing light every second."
                )
            ),
            orbitRadiusFraction = 0f,
            orbitSpeedFactor = 0f,
            orbitDotSizeDp = 46f,
            initialAngleDeg = 0f
        ),
        CelestialBody(
            id = "mercury",
            orderLabel = "#1",
            orderIndex = 1,
            name = "Mercury",
            nickname = "The Speedy Little World",
            type = BodyType.ROCKY,
            accentColor = MercuryColor,
            secondaryColor = OrbitViolet,
            glowColor = MercuryColor,
            earthSizeRatio = 0.38f,
            earthSizeLabel = "About one-third of Earth",
            moonsCount = "0 moons",
            temperature = "Hot days, freezing nights",
            dayLength = "59 Earth days",
            distanceFromSun = "Closest planet to the Sun",
            helloLine = "Zoom! I'm Mercury, the smallest and fastest planet! I race around the Sun in just 88 days!",
            quickTeaser = "Smallest planet and the fastest racer around the Sun.",
            storyParagraphs = listOf(
                "Mercury is the closest planet to the Sun and the tiniest planet in our solar system.",
                "Because it is covered in round rocky craters, Mercury looks a lot like Earth's Moon!",
                "It zips around the Sun faster than any other planet, finishing a whole birthday year in only 88 days."
            ),
            funFacts = listOf(
                FunFact(
                    id = "mer_f1",
                    title = "Hot and Cold!",
                    text = "Mercury has almost no blanket of air, so daytime is super hot while nighttime is icy cold.",
                    spokenText = "Fun fact! Mercury has almost no air blanket, so daytime is scorching hot and nighttime is freezing cold!"
                ),
                FunFact(
                    id = "mer_f2",
                    title = "Speedy Birthdays",
                    text = "If you lived on Mercury, you would celebrate a birthday every three Earth months!",
                    spokenText = "Fun fact! On Mercury, a whole year is only 88 Earth days. You'd have birthdays super fast!"
                ),
                FunFact(
                    id = "mer_f3",
                    title = "Iron Heart",
                    text = "Inside Mercury hides a giant core made of heavy iron metal.",
                    spokenText = "Fun fact! Deep inside Mercury is a giant core made mostly of iron."
                )
            ),
            orbitRadiusFraction = 0.24f,
            orbitSpeedFactor = 1.65f,
            orbitDotSizeDp = 15f,
            initialAngleDeg = 20f
        ),
        CelestialBody(
            id = "venus",
            orderLabel = "#2",
            orderIndex = 2,
            name = "Venus",
            nickname = "The Sparkly Cloud Planet",
            type = BodyType.ROCKY,
            accentColor = VenusColor,
            secondaryColor = StarlightGold,
            glowColor = VenusColor,
            earthSizeRatio = 0.95f,
            earthSizeLabel = "Almost the same size as Earth",
            moonsCount = "0 moons",
            temperature = "465 °C (hottest planet!)",
            dayLength = "243 Earth days",
            distanceFromSun = "2nd planet from the Sun",
            helloLine = "Hello! I'm Venus! My thick golden clouds shine brightly in the evening sky—and I'm the hottest planet!",
            quickTeaser = "Wrapped in golden clouds and the hottest planet of all.",
            storyParagraphs = listOf(
                "Venus is Earth's next-door neighbor and is almost the exact same size as our home planet.",
                "Thick yellow clouds trap heat inside like a super cozy blanket, making Venus even hotter than Mercury!",
                "Venus is also a rebel—it spins backward compared to almost every other planet."
            ),
            funFacts = listOf(
                FunFact(
                    id = "ven_f1",
                    title = "Backwards Spinner",
                    text = "On Venus, the Sun rises in the west and sets in the east because it spins the opposite way!",
                    spokenText = "Fun fact! Venus spins backward, so the Sun would rise in the west and set in the east!"
                ),
                FunFact(
                    id = "ven_f2",
                    title = "Bright Evening Star",
                    text = "After the Moon, Venus is the brightest natural thing you can spot in the night sky.",
                    spokenText = "Fun fact! After the Moon, Venus shines brighter in our night sky than any other planet or star!"
                ),
                FunFact(
                    id = "ven_f3",
                    title = "Super Long Day",
                    text = "One spin day on Venus takes longer than its entire trip year around the Sun!",
                    spokenText = "Fun fact! Venus spins so slowly that one Venus day is longer than one Venus year!"
                )
            ),
            orbitRadiusFraction = 0.34f,
            orbitSpeedFactor = 1.25f,
            orbitDotSizeDp = 20f,
            initialAngleDeg = 135f
        ),
        CelestialBody(
            id = "earth",
            orderLabel = "#3",
            orderIndex = 3,
            name = "Earth",
            nickname = "Our Home Blue Marble",
            type = BodyType.ROCKY,
            accentColor = EarthOcean,
            secondaryColor = EarthLand,
            glowColor = NebulaMint,
            earthSizeRatio = 1.0f,
            earthSizeLabel = "That's us! Just right!",
            moonsCount = "1 friendly Moon",
            temperature = "15 °C average (cozy!)",
            dayLength = "24 hours",
            distanceFromSun = "3rd planet from the Sun",
            helloLine = "Hey friend! I'm Earth, your cozy home! Blue oceans, green forests, fluffy clouds, and YOU live right here!",
            quickTeaser = "Our ocean-covered home planet, bursting with life.",
            storyParagraphs = listOf(
                "Earth is the third planet from the Sun and the only world we know with plants, animals, and kids!",
                "Scientists say Earth sits in the Goldilocks Zone—not too hot and not too cold, just right for liquid water.",
                "More than two-thirds of Earth is covered in shimmering blue oceans, watched over by our glowing Moon."
            ),
            funFacts = listOf(
                FunFact(
                    id = "ear_f1",
                    title = "Air Blanket Shield",
                    text = "Earth's atmosphere gives us air to breathe and shields us from tiny falling space rocks.",
                    spokenText = "Fun fact! Earth's invisible air blanket gives us oxygen to breathe and protects us from tiny space rocks!"
                ),
                FunFact(
                    id = "ear_f2",
                    title = "Spinning Fast",
                    text = "Right now, Earth is spinning smoothly to give us bright mornings and starry nights!",
                    spokenText = "Fun fact! Right now Earth is gently spinning once every 24 hours, giving us sunny days and starry nights!"
                ),
                FunFact(
                    id = "ear_f3",
                    title = "Our Loyal Moon",
                    text = "The Moon helps pull ocean tides back and forth along beaches all around the world.",
                    spokenText = "Fun fact! Our Moon's gentle pull makes the ocean waves and tides rise and fall every day!"
                )
            ),
            orbitRadiusFraction = 0.45f,
            orbitSpeedFactor = 1.0f,
            orbitDotSizeDp = 22f,
            initialAngleDeg = 250f
        ),
        CelestialBody(
            id = "mars",
            orderLabel = "#4",
            orderIndex = 4,
            name = "Mars",
            nickname = "The Rusty Red Planet",
            type = BodyType.ROCKY,
            accentColor = MarsColor,
            secondaryColor = SolarCoral,
            glowColor = MarsColor,
            earthSizeRatio = 0.53f,
            earthSizeLabel = "About half the width of Earth",
            moonsCount = "2 tiny moons",
            temperature = "-65 °C average (chilly!)",
            dayLength = "24 hours 37 minutes",
            distanceFromSun = "4th planet from the Sun",
            helloLine = "Howdy explorer! I'm Mars, the Red Planet! My dusty soil is rusty red, and little robot rovers drive on me!",
            quickTeaser = "Rusty red desert world explored by brave robot rovers.",
            storyParagraphs = listOf(
                "Mars gets its famous reddish-orange glow from iron dust covering its rocks—just like rust on an old bike!",
                "It has icy white caps at its north and south poles, plus deep dusty canyons and giant extinct volcanoes.",
                "Real robot rovers sent from Earth are rolling across Mars right now, snapping photos and hunting for clues."
            ),
            funFacts = listOf(
                FunFact(
                    id = "mar_f1",
                    title = "Tallest Mountain",
                    text = "Olympus Mons on Mars is the tallest volcano in the solar system—nearly three times Mount Everest!",
                    spokenText = "Fun fact! Olympus Mons on Mars is the tallest volcano in the whole solar system, nearly three times taller than Mount Everest!"
                ),
                FunFact(
                    id = "mar_f2",
                    title = "Blue Sunsets",
                    text = "Because of tiny dust floating in Mars's sky, sunsets on Mars look soft blue!",
                    spokenText = "Fun fact! Sunsets on Mars look cool and blue instead of orange!"
                ),
                FunFact(
                    id = "mar_f3",
                    title = "Bouncy Jumps",
                    text = "Mars has weaker gravity than Earth, so you could jump almost three times higher there!",
                    spokenText = "Fun fact! On Mars, you would feel lighter and could jump almost three times higher than on Earth!"
                )
            ),
            orbitRadiusFraction = 0.56f,
            orbitSpeedFactor = 0.78f,
            orbitDotSizeDp = 18f,
            initialAngleDeg = 45f
        ),
        CelestialBody(
            id = "jupiter",
            orderLabel = "#5",
            orderIndex = 5,
            name = "Jupiter",
            nickname = "The Striped Giant King",
            type = BodyType.GAS_GIANT,
            accentColor = JupiterColor,
            secondaryColor = SolarCoral,
            glowColor = JupiterColor,
            earthSizeRatio = 11.2f,
            earthSizeLabel = "11× wider than Earth!",
            moonsCount = "95 moons!",
            temperature = "-110 °C cloud tops",
            dayLength = "10 hours (super fast!)",
            distanceFromSun = "5th planet from the Sun",
            helloLine = "WHOA! I'm Jupiter, the biggest planet of all! I have swirling caramel stripes and a giant red storm!",
            quickTeaser = "The biggest planet of all, wearing swirling cloud stripes.",
            storyParagraphs = listOf(
                "Jupiter is so gigantic that all the other planets in our solar system could fit inside it twice!",
                "Instead of solid ground to stand on, Jupiter is made of swirling layers of colorful gas and fluffy clouds.",
                "Even though it's huge, Jupiter spins faster than any other planet—one whole day lasts just ten hours!"
            ),
            funFacts = listOf(
                FunFact(
                    id = "jup_f1",
                    title = "The Great Red Spot",
                    text = "That big swirly red oval is a giant wind storm bigger than all of Planet Earth!",
                    spokenText = "Fun fact! Jupiter's Great Red Spot is a giant swirling storm bigger than our entire planet Earth!"
                ),
                FunFact(
                    id = "jup_f2",
                    title = "Huge Moon Family",
                    text = "Jupiter has 95 known moons! Its four biggest moons were spotted over 400 years ago.",
                    spokenText = "Fun fact! Jupiter has a giant family of 95 moons zooming around it!"
                ),
                FunFact(
                    id = "jup_f3",
                    title = "Shortest Day",
                    text = "Jupiter whips around so quickly that bedtime comes every ten hours.",
                    spokenText = "Fun fact! A day on Jupiter is only 10 hours long—the shortest day of any planet!"
                )
            ),
            orbitRadiusFraction = 0.68f,
            orbitSpeedFactor = 0.52f,
            orbitDotSizeDp = 30f,
            initialAngleDeg = 195f
        ),
        CelestialBody(
            id = "saturn",
            orderLabel = "#6",
            orderIndex = 6,
            name = "Saturn",
            nickname = "The Dazzling Ring Star",
            type = BodyType.GAS_GIANT,
            accentColor = SaturnColor,
            secondaryColor = StarlightGold,
            glowColor = SaturnColor,
            earthSizeRatio = 9.45f,
            earthSizeLabel = "9× wider than Earth!",
            moonsCount = "146 moons!",
            temperature = "-140 °C cloud tops",
            dayLength = "10.7 hours",
            distanceFromSun = "6th planet from the Sun",
            helloLine = "Ta-da! I'm Saturn! Check out my sparkling rings made of billions of icy snowballs zooming in circles!",
            quickTeaser = "Famous golden giant ringed by sparkling ice and rock.",
            storyParagraphs = listOf(
                "Saturn is the showstopper of the solar system, famous for its wide, glittering golden rings.",
                "Those rings aren't solid hoops—they're billions of chunks of sparkling ice, snow, and dust dancing together!",
                "Saturn is so light and airy for its size that if you had a bathtub big enough, Saturn would actually float!"
            ),
            funFacts = listOf(
                FunFact(
                    id = "sat_f1",
                    title = "Floating Planet",
                    text = "Saturn is less dense than water, meaning it's lighter than a giant pool of bathwater!",
                    spokenText = "Fun fact! Saturn is the lightest planet for its size—in a gigantic bathtub, it would float!"
                ),
                FunFact(
                    id = "sat_f2",
                    title = "Paper-Thin Rings",
                    text = "Saturn's rings stretch super wide across space, yet in some places they're thinner than a school building!",
                    spokenText = "Fun fact! Even though Saturn's rings are super wide, they are very thin—like a giant sparkling pancake!"
                ),
                FunFact(
                    id = "sat_f3",
                    title = "Titan's Orange Haze",
                    text = "Saturn's biggest moon, Titan, has its own thick orange sky and chilly liquid lakes.",
                    spokenText = "Fun fact! Saturn's moon Titan is bigger than Mercury and has golden orange clouds!"
                )
            ),
            orbitRadiusFraction = 0.79f,
            orbitSpeedFactor = 0.39f,
            orbitDotSizeDp = 28f,
            initialAngleDeg = 320f
        ),
        CelestialBody(
            id = "uranus",
            orderLabel = "#7",
            orderIndex = 7,
            name = "Uranus",
            nickname = "The Sideways Ice Spinner",
            type = BodyType.ICE_GIANT,
            accentColor = UranusColor,
            secondaryColor = NebulaMint,
            glowColor = UranusColor,
            earthSizeRatio = 4.0f,
            earthSizeLabel = "4× wider than Earth",
            moonsCount = "28 moons",
            temperature = "-195 °C (brrr, icy!)",
            dayLength = "17 hours",
            distanceFromSun = "7th planet from the Sun",
            helloLine = "Wheee! I'm Uranus! I roll sideways like a giant mint-blue marble around the Sun!",
            quickTeaser = "A chilly turquoise ice giant that rolls completely sideways.",
            storyParagraphs = listOf(
                "Uranus is a shimmering aqua-blue ice giant—its pale cyan color comes from methane gas in its chilly sky.",
                "Unlike every other planet that spins upright like a top, Uranus is tilted almost flat on its side!",
                "It even has slim, delicate icy rings that loop straight up and down around it."
            ),
            funFacts = listOf(
                FunFact(
                    id = "ura_f1",
                    title = "Rolling Marble",
                    text = "Scientists think a giant space bump long ago tipped Uranus onto its side!",
                    spokenText = "Fun fact! Uranus rolls around the Sun sideways like a big turquoise bowling ball!"
                ),
                FunFact(
                    id = "ura_f2",
                    title = "Super Cold Breeze",
                    text = "Uranus holds the record for the coldest temperatures measured on any planet.",
                    spokenText = "Fun fact! Uranus is super frosty, with some of the coldest weather in the entire solar system!"
                ),
                FunFact(
                    id = "ura_f3",
                    title = "Storybook Moons",
                    text = "Many of Uranus's moons are named after magical characters from plays and poems!",
                    spokenText = "Fun fact! Uranus's moons have fancy storybook names like Titania, Oberon, and Miranda!"
                )
            ),
            orbitRadiusFraction = 0.89f,
            orbitSpeedFactor = 0.28f,
            orbitDotSizeDp = 22f,
            initialAngleDeg = 95f
        ),
        CelestialBody(
            id = "neptune",
            orderLabel = "#8",
            orderIndex = 8,
            name = "Neptune",
            nickname = "The Windy Blue Explorer",
            type = BodyType.ICE_GIANT,
            accentColor = NeptuneColor,
            secondaryColor = OrbitViolet,
            glowColor = OrbitViolet,
            earthSizeRatio = 3.9f,
            earthSizeLabel = "Nearly 4× wider than Earth",
            moonsCount = "16 moons",
            temperature = "-200 °C (freezing winds!)",
            dayLength = "16 hours",
            distanceFromSun = "8th & farthest planet",
            helloLine = "Whoosh! I'm Neptune, the farthest blue planet! My supersonic icy winds blow faster than jet planes!",
            quickTeaser = "Deep sapphire planet with the fastest winds in space.",
            storyParagraphs = listOf(
                "Way out at the frosty edge of the solar system orbits Neptune, glowing a rich sapphire blue.",
                "Because it's so far away from the Sun, Neptune takes 165 Earth years to make just one trip around!",
                "Even way out there, Neptune is bursting with wild weather—its icy winds zoom at over 1,200 miles per hour."
            ),
            funFacts = listOf(
                FunFact(
                    id = "nep_f1",
                    title = "Fastest Winds",
                    text = "Neptune has the fastest winds in the solar system—faster than a speeding fighter jet!",
                    spokenText = "Fun fact! Neptune has the fastest winds of any planet, whipping faster than a supersonic jet!"
                ),
                FunFact(
                    id = "nep_f2",
                    title = "Math Discovery",
                    text = "Neptune was the very first planet found using clever math before anyone saw it in a telescope!",
                    spokenText = "Fun fact! Scientists actually discovered Neptune using math before spotting it with a telescope!"
                ),
                FunFact(
                    id = "nep_f3",
                    title = "Extra-Long Year",
                    text = "Since Neptune was spotted in 1846, it has completed only one full trip around the Sun!",
                    spokenText = "Fun fact! One year on Neptune takes 165 Earth years. That's a super long wait for a birthday!"
                )
            ),
            orbitRadiusFraction = 0.98f,
            orbitSpeedFactor = 0.21f,
            orbitDotSizeDp = 22f,
            initialAngleDeg = 230f
        )
    )

    fun findById(id: String): CelestialBody = bodies.firstOrNull { it.id == id } ?: bodies.first()

    val quizQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "q1",
            topic = QuizTopic.WHO_AM_I,
            prompt = "Who wears dazzling golden rings made of sparkling ice and snow?",
            spokenPrompt = "Who wears dazzling golden rings made of sparkling ice and snow?",
            options = listOf(
                QuizOption("saturn", "Saturn", "saturn"),
                QuizOption("mars", "Mars", "mars"),
                QuizOption("mercury", "Mercury", "mercury"),
                QuizOption("venus", "Venus", "venus")
            ),
            correctOptionId = "saturn",
            celebrationText = "Woohoo! Saturn has the brightest sparkling icy rings!",
            gentleHintText = "Good try! The ring champion is Saturn."
        ),
        QuizQuestion(
            id = "q2",
            topic = QuizTopic.WHO_AM_I,
            prompt = "Which dusty world is called the Red Planet and has robot rovers?",
            spokenPrompt = "Which dusty world is called the Red Planet and has robot rovers rolling on it?",
            options = listOf(
                QuizOption("earth", "Earth", "earth"),
                QuizOption("jupiter", "Jupiter", "jupiter"),
                QuizOption("mars", "Mars", "mars"),
                QuizOption("neptune", "Neptune", "neptune")
            ),
            correctOptionId = "mars",
            celebrationText = "Awesome! Mars glows rusty red and robot rovers explore it!",
            gentleHintText = "Almost! The Red Planet is Mars."
        ),
        QuizQuestion(
            id = "q3",
            topic = QuizTopic.WILD_FACTS,
            prompt = "Which planet is the very hottest of all because thick clouds trap heat?",
            spokenPrompt = "Which planet is the very hottest of all because thick clouds trap heat inside?",
            options = listOf(
                QuizOption("mercury", "Mercury", "mercury"),
                QuizOption("venus", "Venus", "venus"),
                QuizOption("mars", "Mars", "mars"),
                QuizOption("saturn", "Saturn", "saturn")
            ),
            correctOptionId = "venus",
            celebrationText = "Brilliant! Venus is even hotter than Mercury!",
            gentleHintText = "Tricky one! It's Venus—its thick clouds act like a hot blanket."
        ),
        QuizQuestion(
            id = "q4",
            topic = QuizTopic.WHO_AM_I,
            prompt = "Which huge planet is the biggest in our entire solar system?",
            spokenPrompt = "Which huge striped planet is the biggest in our entire solar system?",
            options = listOf(
                QuizOption("jupiter", "Jupiter", "jupiter"),
                QuizOption("uranus", "Uranus", "uranus"),
                QuizOption("earth", "Earth", "earth"),
                QuizOption("neptune", "Neptune", "neptune")
            ),
            correctOptionId = "jupiter",
            celebrationText = "Yay! Jupiter is the giant king with swirling stripes!",
            gentleHintText = "Nice guess! The biggest planet of all is Jupiter."
        ),
        QuizQuestion(
            id = "q5",
            topic = QuizTopic.WILD_FACTS,
            prompt = "Which chilly turquoise planet rolls sideways like a bowling ball?",
            spokenPrompt = "Which chilly turquoise planet rolls sideways like a bowling ball?",
            options = listOf(
                QuizOption("neptune", "Neptune", "neptune"),
                QuizOption("uranus", "Uranus", "uranus"),
                QuizOption("venus", "Venus", "venus"),
                QuizOption("mercury", "Mercury", "mercury")
            ),
            correctOptionId = "uranus",
            celebrationText = "Spot on! Uranus spins completely sideways!",
            gentleHintText = "Close! It's Uranus, our sideways rolling ice giant."
        ),
        QuizQuestion(
            id = "q6",
            topic = QuizTopic.WHO_AM_I,
            prompt = "Which blue planet is our cozy home with oceans, forests, and you?",
            spokenPrompt = "Which blue planet is our cozy home with oceans, forests, and you?",
            options = listOf(
                QuizOption("mars", "Mars", "mars"),
                QuizOption("earth", "Earth", "earth"),
                QuizOption("neptune", "Neptune", "neptune"),
                QuizOption("jupiter", "Jupiter", "jupiter")
            ),
            correctOptionId = "earth",
            celebrationText = "Hooray! Home sweet home, Planet Earth!",
            gentleHintText = "Silly astronaut! Our home planet is Earth."
        ),
        QuizQuestion(
            id = "q7",
            topic = QuizTopic.WILD_FACTS,
            prompt = "Which planet zips around the Sun fastest, finishing a year in 88 days?",
            spokenPrompt = "Which little planet zips around the Sun fastest, finishing a year in just 88 days?",
            options = listOf(
                QuizOption("saturn", "Saturn", "saturn"),
                QuizOption("uranus", "Uranus", "uranus"),
                QuizOption("mercury", "Mercury", "mercury"),
                QuizOption("earth", "Earth", "earth")
            ),
            correctOptionId = "mercury",
            celebrationText = "Zoom zoom! Mercury is the speedy champion!",
            gentleHintText = "Good try! Speedy little Mercury races closest to the Sun."
        ),
        QuizQuestion(
            id = "q8",
            topic = QuizTopic.WILD_FACTS,
            prompt = "Which farthest sapphire planet has the fastest icy winds in space?",
            spokenPrompt = "Which farthest sapphire planet has the fastest icy winds in space?",
            options = listOf(
                QuizOption("neptune", "Neptune", "neptune"),
                QuizOption("jupiter", "Jupiter", "jupiter"),
                QuizOption("venus", "Venus", "venus"),
                QuizOption("mercury", "Mercury", "mercury")
            ),
            correctOptionId = "neptune",
            celebrationText = "Whoosh! You nailed it—Neptune is super windy!",
            gentleHintText = "Almost! The farthest windy blue world is Neptune."
        ),
        QuizQuestion(
            id = "q9",
            topic = QuizTopic.WHO_AM_I,
            prompt = "What giant glowing star sits right at the center of our solar system?",
            spokenPrompt = "What giant glowing star sits right at the center of our solar system?",
            options = listOf(
                QuizOption("sun", "The Sun", "sun"),
                QuizOption("venus", "Venus", "venus"),
                QuizOption("jupiter", "Jupiter", "jupiter"),
                QuizOption("saturn", "Saturn", "saturn")
            ),
            correctOptionId = "sun",
            celebrationText = "Gold star! The Sun holds all eight planets in orbit!",
            gentleHintText = "Good guess! It's our bright golden star, the Sun."
        ),
        QuizQuestion(
            id = "q10",
            topic = QuizTopic.WILD_FACTS,
            prompt = "What is Jupiter's famous Great Red Spot?",
            spokenPrompt = "What is Jupiter's famous Great Red Spot?",
            options = listOf(
                QuizOption("storm", "A giant wind storm"),
                QuizOption("lake", "A lava swimming pool"),
                QuizOption("crater", "A giant crater"),
                QuizOption("moon", "A red moon")
            ),
            correctOptionId = "storm",
            celebrationText = "Super smart! It's a giant storm bigger than Earth!",
            gentleHintText = "Ooh good guess! It's actually a giant swirling wind storm."
        )
    )

    fun buildBadges(progress: AppProgress): List<ExplorerBadge> {
        val discovered = progress.discoveredPlanetIds
        val rockyIds = setOf("mercury", "venus", "earth", "mars")
        val giantIds = setOf("jupiter", "saturn", "uranus", "neptune")
        return listOf(
            ExplorerBadge(
                id = "sun_seeker",
                title = "Sun Seeker",
                description = "Visit and listen to our golden Sun",
                accentColor = SunGlow,
                unlocked = "sun" in discovered
            ),
            ExplorerBadge(
                id = "rocky_explorer",
                title = "Rocky Scout",
                description = "Discover Mercury, Venus, Earth & Mars",
                accentColor = MarsColor,
                unlocked = rockyIds.all { it in discovered }
            ),
            ExplorerBadge(
                id = "giant_tamer",
                title = "Giant Finder",
                description = "Explore all 4 gas & ice giant planets",
                accentColor = UranusColor,
                unlocked = giantIds.all { it in discovered }
            ),
            ExplorerBadge(
                id = "quiz_whiz",
                title = "Quiz Whiz",
                description = "Score 4+ in the Space Voice Quiz",
                accentColor = NebulaMint,
                unlocked = progress.quizBestScore >= 4
            ),
            ExplorerBadge(
                id = "voice_dj",
                title = "Voice DJ",
                description = "Try out different storyteller voices",
                accentColor = OrbitViolet,
                unlocked = progress.voiceChangesCount >= 1
            ),
            ExplorerBadge(
                id = "solar_master",
                title = "Solar Master",
                description = "Discover all 9 worlds in the solar system!",
                accentColor = StarlightGold,
                unlocked = discovered.size >= 9
            )
        )
    }
}
