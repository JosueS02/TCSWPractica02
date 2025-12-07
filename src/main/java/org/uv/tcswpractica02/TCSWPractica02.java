package org.uv.tcswpractica02;

import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.JOptionPane;

/**
 * ConexionDB con = ConexionDB.getInstance();
 *
 * @author josue
 */
public class TCSWPractica02 {

    public static void main(String[] args) {

                DAOEmpleado dao = new DAOEmpleado();
                int opcion = 0;
        
                do {
                    String menu = "=== MENU EMPLEADOS ===\n"
                            + "1. Agregar empleado\n"
                            + "2. Buscar empleado por clave\n"
                            + "3. Modificar empleado\n"
                            + "4. Eliminar empleado\n"
                            + "5. Listar todos los empleados\n"
                            + "6. Salir\n"
                            + "Seleccione una opción:";
        
                    try {
                        opcion = Integer.parseInt(JOptionPane.showInputDialog(menu));
                    } catch (Exception e) {
                        opcion = 0;
                    }
        
                    switch (opcion) {
                        case 1:
                            long clave = Long.parseLong(JOptionPane.showInputDialog("Clave:"));
                            String nombre = JOptionPane.showInputDialog("Nombre:");
                            String direccion = JOptionPane.showInputDialog("Direccion:");
                            String telefono = JOptionPane.showInputDialog("Telefono:");
        
                            PojoEmpleado emp = new PojoEmpleado();
                            emp.setClave(clave);
                            emp.setNombre(nombre);
                            emp.setDireccion(direccion);
                            emp.setTelefono(telefono);
        
                            boolean ok = dao.guardar(emp);
                            JOptionPane.showMessageDialog(null, ok ? "Empleado guardado" : "Error al guardar");
                            break;
        
                        case 2:
                            clave = Long.parseLong(JOptionPane.showInputDialog("Clave del empleado a buscar:"));
                            emp = dao.findById(clave);
                            if (emp != null) {
                                JOptionPane.showMessageDialog(null,
                                        "Empleado encontrado:\nClave: " + emp.getClave()
                                        + "\nNombre: " + emp.getNombre()
                                        + "\nDireccion: " + emp.getDireccion()
                                        + "\nTelefono: " + emp.getTelefono());
                            } else {
                                JOptionPane.showMessageDialog(null, "No existe el empleado con clave " + clave);
                            }
                            break;
        
                        case 3:
                            clave = Long.parseLong(JOptionPane.showInputDialog("Clave del empleado a modificar:"));
                            emp = dao.findById(clave);
                            if (emp != null) {
                                String nuevoNombre = JOptionPane.showInputDialog("Nuevo nombre:", emp.getNombre());
                                String nuevaDireccion = JOptionPane.showInputDialog("Nueva direccion:", emp.getDireccion());
                                String nuevoTelefono = JOptionPane.showInputDialog("Nuevo telefono:", emp.getTelefono());
        
                                emp.setNombre(nuevoNombre);
                                emp.setDireccion(nuevaDireccion);
                                emp.setTelefono(nuevoTelefono);
        
                                dao.modificar(emp, clave);
                                JOptionPane.showMessageDialog(null, "Empleado modificado");
                            } else {
                                JOptionPane.showMessageDialog(null, "Empleado no encontrado");
                            }
                            break;
        
                        case 4:
                            clave = Long.parseLong(JOptionPane.showInputDialog("Clave del empleado a eliminar:"));
                            emp = dao.eliminar(clave);
                            JOptionPane.showMessageDialog(null, emp != null ? "Empleado eliminado" : "No se eliminó");
                            break;
        
                        case 5:
                            List<PojoEmpleado> lista = dao.findAll();
                            StringBuilder sb = new StringBuilder("=== Lista de empleados ===\n");
                            for (PojoEmpleado e : lista) {
                                sb.append("Clave: ").append(e.getClave())
                                        .append(" | Nombre: ").append(e.getNombre())
                                        .append(" | Direccion: ").append(e.getDireccion())
                                        .append(" | Telefono: ").append(e.getTelefono())
                                        .append("\n");
                            }
                            JOptionPane.showMessageDialog(null, sb.toString());
                            break;
        
                        case 6:
                            JOptionPane.showMessageDialog(null, "Saliendo del sistema...");
                            break;
        
                        default:
                            if (opcion != 0) {
                                JOptionPane.showMessageDialog(null, "Opción inválida");
                            }
                    }
        
                } while (opcion != 6);

    }
}
