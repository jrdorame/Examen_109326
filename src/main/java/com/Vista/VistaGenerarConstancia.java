
package com.Vista;
import com.Interfaces.IControladorGenerarConstancia;
import com.Modelo.AlumnoDTO;
import javax.swing.*;
import java.awt.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
/**
 *
 * @author Dórame
 */
public class VistaGenerarConstancia extends JFrame{
    
    private JTextField txtBuscarId;
    private JList<AlumnoDTO> listaAlumnos;
    private JButton btnSalir;
    private JPanel panelConstancia;
    private IControladorGenerarConstancia controlador;
    //private JLabel lblLogo;
    // MUESTRA DE DATOS DEL ALUMMNO
    private JPanel panelDatosAlumno;
    private JTextField txtIdAlumno;
    private JTextField txtNombre;
    private JTextField txtSemestre;
    private JTextField txtMaterias;
    private JTextField txtCalificacion;
   private JButton btnGenerarConstancia; 
   private JTextArea txtConstancia;
    
   /**
    * CONSTRUCTOR
    */
    public VistaGenerarConstancia() {
        configurarVentana();
        inicializarComponentes();
        configurarEventos();
        layoutComponentes();
        panelDatosAlumno.setVisible(false);//OCULTA PANEL DATOS ALUMNO
        panelDatosAlumno.setVisible(false);
        btnGenerarConstancia.setVisible(false);
    }

    /**
     * CONFIGURACION VISTA
     */
    private void configurarVentana()  {
        setTitle("Generación de Constancia");
        setSize(1100, 650);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setResizable(false);
        getContentPane().setBackground(Color.WHITE);      
    }

    /**
     * COMPONENTES
     */
    private void inicializarComponentes() {

        txtBuscarId = new JTextField(15);
        txtBuscarId.setPreferredSize(new Dimension(250, 35));

        listaAlumnos = new JList<>(new DefaultListModel<>());
        listaAlumnos.setSelectionMode(ListSelectionModel.SINGLE_SELECTION);

        btnSalir = new JButton("SALIR");
        btnSalir.setBackground(new Color(0, 153, 0));
        btnSalir.setForeground(Color.WHITE);
        btnSalir.setFocusPainted(false);
        btnSalir.addActionListener(e -> System.exit(0));

        panelConstancia = new JPanel();
        panelConstancia.setBackground(Color.WHITE);
        panelConstancia.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 2));
        panelConstancia.setPreferredSize(new Dimension(400, 450));
       // lblLogo = new JLabel(); 
       // lblLogo.setIcon(cargarLogo( 80, 80));
       
       //MUESTRA DE DATOS DEL ALUMNO
       panelDatosAlumno = new JPanel();
        panelDatosAlumno.setBackground(Color.WHITE);
        panelDatosAlumno.setBorder(BorderFactory.createLineBorder(Color.LIGHT_GRAY, 1));
        panelDatosAlumno.setPreferredSize(new Dimension(260, 420));
        panelDatosAlumno.setLayout(new GridLayout(10, 1, 5, 5));

        // TEXTFIELDS DATOS ALUMNO
        txtIdAlumno = new JTextField();
        txtNombre = new JTextField();
        txtSemestre = new JTextField();
        txtMaterias = new JTextField();
        txtCalificacion = new JTextField();

        // BLOQUEOD E TXTBX
        txtIdAlumno.setEditable(false);
        txtNombre.setEditable(false);
        txtSemestre.setEditable(false);
        txtMaterias.setEditable(false);
        txtCalificacion.setEditable(false);

        // PANEL PARA LOS DATOS DEL AL.
        panelDatosAlumno.add(new JLabel("ID Alumno"));
        panelDatosAlumno.add(txtIdAlumno);

        panelDatosAlumno.add(new JLabel("Nombre"));
        panelDatosAlumno.add(txtNombre);

        panelDatosAlumno.add(new JLabel("Semestre"));
        panelDatosAlumno.add(txtSemestre);

        panelDatosAlumno.add(new JLabel("Materias"));
        panelDatosAlumno.add(txtMaterias);

        panelDatosAlumno.add(new JLabel("Calificación general"));
        panelDatosAlumno.add(txtCalificacion);
        
        //BOTON GENERAR CONSTANCIA
        btnGenerarConstancia = new JButton("GENERAR CONSTANCIA");
        btnGenerarConstancia.setBackground(new Color(0, 153, 0)); 
        btnGenerarConstancia.setForeground(Color.WHITE);
        btnGenerarConstancia.setFocusPainted(false);
        
        // PANEL CERTIFICADOO
        txtConstancia = new JTextArea();
        txtConstancia.setEditable(false);
        txtConstancia.setLineWrap(true);
        txtConstancia.setWrapStyleWord(true);
        txtConstancia.setFont(new Font("Serif", Font.PLAIN, 14));
    }

    private void layoutComponentes() {

        setLayout(new BorderLayout());

        //PANEL SUPERIOR TITULO Y BUSQUEDA DE ID
        JPanel panelSuperior = new JPanel(new BorderLayout());
        panelSuperior.setBorder(BorderFactory.createEmptyBorder(15, 20, 15, 20));
        panelSuperior.setBackground(Color.WHITE);

        // Panel izquierdo (logo)
        //  JPanel panelLogo = new JPanel(new FlowLayout(FlowLayout.LEFT));
        //  panelLogo.add(lblLogo);

        // PANEL BUSQUEDA
        JPanel panelBusqueda = new JPanel();
        panelBusqueda.setBackground(Color.WHITE);
        panelBusqueda.add(new JLabel("Ingresa ID; "));
        panelBusqueda.add(txtBuscarId);

        
        panelSuperior.add(panelBusqueda, BorderLayout.CENTER);
        add(panelSuperior, BorderLayout.NORTH);

        // PANEL DEL JLIST
        JPanel panelIzquierdo = new JPanel();
        panelIzquierdo.setLayout(new BorderLayout());
        panelIzquierdo.setPreferredSize(new Dimension(330, 0));
        panelIzquierdo.setBorder(BorderFactory.createEmptyBorder(20, 80, 20, 20));
        panelIzquierdo.setBackground(Color.WHITE);

        JScrollPane scroll = new JScrollPane(listaAlumnos);
        scroll.setPreferredSize(new Dimension(250,250));
        panelIzquierdo.add(scroll, BorderLayout.NORTH);
        
        //PANEL BTN SALIR
        JPanel panelSalir = new JPanel();
        panelSalir.setBackground(Color.WHITE);
        panelSalir.add(btnSalir);
        panelIzquierdo.add(panelSalir, BorderLayout.SOUTH);
        add(panelIzquierdo, BorderLayout.WEST);

        //PANEL JTEXT DE LA CONSTANCIA
        JPanel panelDerecho = new JPanel(new FlowLayout(FlowLayout.RIGHT, 20, 20));
        panelDerecho.setBackground(Color.WHITE);
        panelDerecho.add(panelConstancia);
        
        // PANEL CENTRAL DATOS ALUMNO
        JPanel panelCentral = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 20));
        panelCentral.setBackground(Color.WHITE);
        panelCentral.setLayout(new BoxLayout(panelCentral, BoxLayout.Y_AXIS));
        panelCentral.add(panelDatosAlumno);

        panelCentral.add(Box.createRigidArea(new Dimension(0, 10))); 
        panelCentral.add(btnGenerarConstancia);
        add(panelCentral, BorderLayout.CENTER);

        // Panel certificado a la derecha
        add(panelDerecho, BorderLayout.EAST);
        
        //PANEL CERTIFICAO
        panelConstancia.setLayout(new BorderLayout());
        panelConstancia.add(new JScrollPane(txtConstancia), BorderLayout.CENTER);
    }
    
    
    public void setControlador(IControladorGenerarConstancia controlador) {
              this.controlador = controlador;
        }
    
    private void configurarEventos() {

       txtBuscarId.getDocument().addDocumentListener(new DocumentListener() {
         /**
          * LISTENER SELECCION DE ALUMNO EN LISTA
          */
        @Override
        public void insertUpdate(DocumentEvent e) {
            notificarBusqueda();
        }

        @Override
        public void removeUpdate(DocumentEvent e) {
            notificarBusqueda();
        }

        @Override
        public void changedUpdate(DocumentEvent e) {
            notificarBusqueda();
        }
        //BUSCAR ALUMNOS COINCIDENCIA POR DIGITO INGRESADO
        private void notificarBusqueda() {
        if (controlador != null) {
            AlumnoDTO dto = new AlumnoDTO();
            dto.setId(txtBuscarId.getText());
              controlador.buscarAlumno(dto);
            }
             txtConstancia.setText("");
        }
    });
       //MOSTRAR DATOS DEL ALUMNO SELECCIONADO
       listaAlumnos.addListSelectionListener(e -> {
        if (!e.getValueIsAdjusting()) {

            AlumnoDTO alumno = listaAlumnos.getSelectedValue();

            if (alumno != null) {
                controlador.BuscarDatos(alumno);
                txtConstancia.setText("");
                
            } else {
                panelDatosAlumno.setVisible(false);
                btnGenerarConstancia.setVisible(false);
            }
        }
       });
       
       
       // GENERACION DE CONSTANCIA
        btnGenerarConstancia.addActionListener(e -> {
        AlumnoDTO alumno = listaAlumnos.getSelectedValue();
           if (alumno != null && controlador != null) {
                  controlador.GenerarConstancia(alumno);
            }
        });
    }
    /**
     * Obtener lista de alumnos.
     * @return 
     */
        public JList<AlumnoDTO> getListaAlumnos() {
        return listaAlumnos;
    }
        
       /**
        * METODO PARA MOSTRAR DATOS DEL ALUMNO
        * @param alumno 
        */
    public void mostrarDatosAlumno(AlumnoDTO alumno) {
        if (alumno != null) {
            panelDatosAlumno.setVisible(true);
            btnGenerarConstancia.setVisible(true); //  mostrar botón

            txtIdAlumno.setText(alumno.getId());
            txtNombre.setText(alumno.getNombre());
            txtSemestre.setText(alumno.getSemestre());
            txtMaterias.setText(String.valueOf(alumno.getMaterias()));
            txtCalificacion.setText(String.valueOf(alumno.getCalificacion()));

            panelDatosAlumno.revalidate();
            panelDatosAlumno.repaint();
       }
   }
     // METODO MOSTRAR CONSTANCIA FORMATO
     public void mostrarConstancia(String texto) {
        txtConstancia.setText(texto);
     }
   
 }

