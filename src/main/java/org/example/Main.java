package org.example;

import org.example.math.Vector3f;
import org.example.model.Model;
import org.example.model.ModelNormals;
import org.example.objreader.ObjReader;

import java.nio.file.Files;
import java.nio.file.Path;

public class Main {
    public static void main(String[] args) throws Exception {
        String path = args.length > 0 ? args[0] : "3DModels/Cube.obj";
        String content = Files.readString(Path.of(path));

        Model model = ObjReader.read(content);
        System.out.println("Вершин: " + model.vertices.size()
                + ", полигонов: " + model.polygons.size()
                + ", нормалей в файле: " + model.normals.size());

        ModelNormals.recalculate(model);

        System.out.println("Вычисленные нормали:");
        for (int i = 0; i < model.normals.size(); i++) {
            Vector3f n = model.normals.get(i);
            System.out.printf("vn[%d] = (%.3f, %.3f, %.3f)%n", i, n.x, n.y, n.z);
        }
    }
}