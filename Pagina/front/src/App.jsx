import { useState } from 'react';
import {
  Navbar,
  NavBody,
  NavItems,
  NavbarLogo,
  NavbarButton,
  MobileNav,
  MobileNavHeader,
  MobileNavMenu,
  MobileNavToggle,
} from './components/ui/resizable-navbar';

function App() {
  const [isOpen, setIsOpen] = useState(false);

  const navItems = [
    { name: "Productos", link: "#home" },
    { name: "Acerca de", link: "#about" },
    { name: "Servicios", link: "#services" },
    { name: "Contacto", link: "#contact" },
  ];

  return (
    <div className="relative min-h-screen w-full bg-white dark:bg-neutral-950">
      {/* Navbar para Desktop */}
      <Navbar>
        <NavBody>
          <NavbarLogo />
          <NavItems items={navItems} />
          <div className="flex space-x-2">
            <NavbarButton variant="secondary" href="#login">
              Ingresar
            </NavbarButton>
            <NavbarButton variant="primary" href="#signup">
              Registrarse
            </NavbarButton>
          </div>
        </NavBody>

        {/* Navbar para Mobile */}
        <MobileNav>
          <MobileNavHeader>
            <NavbarLogo />
            <MobileNavToggle isOpen={isOpen} onClick={() => setIsOpen(!isOpen)} />
          </MobileNavHeader>

          <MobileNavMenu isOpen={isOpen} onClose={() => setIsOpen(false)}>
            {navItems.map((item, idx) => (
              <a
                key={idx}
                href={item.link}
                onClick={() => setIsOpen(false)}
                className="w-full text-neutral-600 dark:text-neutral-300"
              >
                {item.name}
              </a>
            ))}
            <div className="flex w-full flex-col gap-2 pt-4">
              <NavbarButton variant="secondary" href="#login">
                Ingresar
              </NavbarButton>
              <NavbarButton variant="primary" href="#signup">
                Registrarse
              </NavbarButton>
            </div>
          </MobileNavMenu>
        </MobileNav>
      </Navbar>

      {/* Contenido de ejemplo */}
      <div className="mx-auto max-w-7xl px-4 py-20">
        <section id="home" className="min-h-screen pt-20">
          <h1 className="text-4xl font-bold text-neutral-900 dark:text-white">
            Sección de Inicio
          </h1>
          <p className="mt-4 text-neutral-600 dark:text-neutral-300">
            Lorem ipsum dolor sit amet consectetur adipisicing elit. Placeat numquam animi quidem, natus accusantium corporis, eos illo expedita veritatis dolorem fugiat pariatur reiciendis praesentium, deleniti molestias doloribus odio modi? Iure!
          </p>
        </section>

        <section id="about" className="min-h-screen pt-20">
          <h2 className="text-3xl font-bold text-neutral-900 dark:text-white">
            About Section
          </h2>
          <p className="mt-4 text-neutral-600 dark:text-neutral-300">
            Keep scrolling...
          </p>
        </section>

        <section id="services" className="min-h-screen pt-20">
          <h2 className="text-3xl font-bold text-neutral-900 dark:text-white">
            Services Section
          </h2>
        </section>

        <section id="contact" className="min-h-screen pt-20">
          <h2 className="text-3xl font-bold text-neutral-900 dark:text-white">
            Contact Section
          </h2>
        </section>
      </div>
    </div>
  );
}

export default App;