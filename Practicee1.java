package practice;

import java.util.ArrayList;
import java.util.List;

public class Practicee1<T> {

    private List<T> gpuList = new ArrayList<>();

    public void addGPU(T gpu) {
        gpuList.add(gpu);
    }


    public void showGPUs() {
        gpuList.forEach(g -> System.out.println(" - " + g));
    }

    
    public boolean searchGPU(T gpu) {
        return gpuList.stream()
                      .anyMatch(item -> item.equals(gpu));
    }
}
