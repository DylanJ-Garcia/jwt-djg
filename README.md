# Dependencias 
- Spring Web
- Spring Data JPA
- Lombok
- Spring Security
- OAuth2 Resource Server


src/main/java/com/tuempresa/proyecto
├── config                     <--- AQUÍ
│   ├── JwtConfig.java         # Definición de Encoder y Decoder
│   └── SecurityConfig.java    # Configuración de rutas y filtros

src/main/java/com/tuempresa/proyecto
├── config                      # Configuraciones globales (CORS, Swagger, etc.)
│   └── SecurityConfig.java     # Configuración de SecurityFilterChain y JWT
├── controller                  # Entry points de la API (REST Controllers)
│   ├── auth                    # Controladores de Login y Registro
│   └── management              # Controladores de Usuarios, Grupos, etc.
├── dto                         # Data Transfer Objects (Usa Records de Java 21)
│   ├── request                 # DTOs de entrada (LoginRequest, UserCreateDTO)
│   └── response                # DTOs de salida (AuthResponse, UserDTO)
├── exception                   # Manejo global de excepciones (@ControllerAdvice)
├── model                       # Entidades JPA (Tablas)
│   ├── User.java
│   ├── Role.java
│   ├── Group.java
│   └── Permission.java
├── repository                  # Interfaces de Spring Data JPA
│   ├── UserRepository.java
│   ├── RoleRepository.java
│   ├── GroupRepository.java
│   └── PermissionRepository.java
├── security                    # Lógica específica de JWT y OAuth2
│   ├── JwtService.java         # Generación y lectura de Tokens
│   └── CustomUserDetailsService.java # Carga de usuario desde DB para Security
└── service                     # Lógica de negocio
    ├── interfaces              # Interfaces de servicios
    └── impl                    # Implementaciones de servicios