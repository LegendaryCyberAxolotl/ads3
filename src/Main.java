public class Main {
    public static void main(String[] args) {

        Experiment exp = new Experiment();
        exp.runAllExperiments();

        PythonRunner runner = new PythonRunner();
        runner.runScript();
    }
}