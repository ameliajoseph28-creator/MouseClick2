
    //vvvvvvvvvvvvvvvvvvvvvvvvvvvvvv DON'T CHANGE! vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv
// Graphics Libraries
import javax.swing .*;
import java.awt .*;
import java.awt.event.MouseEvent;
import java.awt.event.MouseListener;
import java.awt.image.BufferStrategy;

    //^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
    public class MouseClick implements Runnable, MouseListener {

        //Sets the width and height of the program window
        final int WIDTH = 1000;
        final int HEIGHT = 700;


        Guppy guppy;
        Guppy goby;


        //Variable Definition Section
        //You can set their initial values too
        // Like Mario mario = new Mario(); //


        // Initialize your variables and construct your program objects here.
        public MouseClick() { // BasicGameApp constructor
            setUpGraphics();
            canvas.addMouseListener(this);

            guppy = new Guppy(500,200,10,2,200,200);
            guppy.aliveimage = Toolkit.getDefaultToolkit().getImage("Guppy.jpg");
            guppy.deadimage = Toolkit.getDefaultToolkit().getImage("Goby.jpg");
            guppy.name = "GUPPYYYYYYYYYYYY!!";


            //variable and objects
            //create (construct) the objects needed for the game


        }
        // end BasicGameApp constructor

        public void moveThings() {
            //call the move() code for each object  -

        }

        //Paints things on the screen using bufferStrategy
        private void render() {
            Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
            g.clearRect(0, 0, WIDTH, HEIGHT);

            //draw the images
            // Signature: drawImage(Image img, int x, int y, int width, int height, ImageObserver observer)
            if (guppy.isAlive == true){
                g.drawImage(guppy.aliveimage,guppy.xpos, guppy.ypos, guppy.width, guppy.height, null);
            }
            else {
                g.drawImage(guppy.deadimage, guppy.xpos, guppy.ypos, guppy.width, guppy.height, null);
            }
            // Keep the code below at the end of render()
            g.dispose();
            bufferStrategy.show();
        }


        //XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
//vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv DON'T CHANGE! vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv
        //Declare the variables needed for the graphics
        public JFrame frame;
        public Canvas canvas;
        public JPanel panel;
        public BufferStrategy bufferStrategy;

        // PSVM: This is the code that runs first and automatically
        public static void main(String[] args) {
            MouseClick ex = new MouseClick();   //creates a new instance of the game
            new Thread(ex).start();                 //creates a threads & starts up the code in the run( ) method
        }

        // main thread
        // this is the code that plays the game after you set things up
        public void run() {
            //for the moment we will loop things forever.
            while (true) {
                moveThings();  //move all the game objects
                render();  // paint the graphics
                pause(10); // sleep for 10 ms
            }
        }

        //Pauses or sleeps the computer for the amount specified in milliseconds
        public void pause(int time) {
            try {
                Thread.sleep(time);
            } catch (InterruptedException e) {
            }
        }

        private Image getImage(String filename) {
            return Toolkit.getDefaultToolkit().getImage(filename);
        }

        //Graphics setup method
        private void setUpGraphics() {
            frame = new JFrame("Application Template");   //Create the program window or frame.  Names it.

            panel = (JPanel) frame.getContentPane();  //sets up a JPanel which is what goes in the frame
            panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));  //sizes the JPanel
            panel.setLayout(null);   //set the layout

            // creates a canvas which is a blank rectangular area of the screen onto which the application can draw
            // and trap input events (Mouse and Keyboard events)
            canvas = new Canvas();
            canvas.setBounds(0, 0, WIDTH, HEIGHT);
            canvas.setIgnoreRepaint(true);

            panel.add(canvas);  // adds the canvas to the panel.

            // frame operations
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);  //makes the frame close and exit nicely
            frame.pack();  //adjusts the frame and its contents so the sizes are at their default or larger
            frame.setResizable(false);   //makes it so the frame cannot be resized
            frame.setVisible(true);      //IMPORTANT!!!  if the frame is not set to visible it will not appear on the screen!

            // sets up things so the screen displays images nicely.
            canvas.createBufferStrategy(2);
            bufferStrategy = canvas.getBufferStrategy();
            canvas.requestFocus();
            System.out.println("DONE graphic setup");
        }

        @Override
        public void mouseClicked(MouseEvent e) {

        }

        @Override
        public void mousePressed(MouseEvent e) {
            System.out.println("Mouse Clicked");
            int mouseX = e.getX();
            int mouseY = e.getY();
            if(guppy.hitbox.contains(mouseX, mouseY)){
                System.out.println("Clicked on GUPPPYYYY");
                guppy.isAlive = false;
            }
            else{
                System.out.println("MISCLICK");
            }
        }

        @Override
        public void mouseReleased(MouseEvent e) {
            int mouseX = e.getX();
            int mouseY = e.getY();
            if(guppy.hitbox.contains(mouseX, mouseY)){
                guppy.isAlive = true;
            }
            else{
                System.out.println("MISCLICK");
            }
        }

        @Override
        public void mouseEntered(MouseEvent e) {

        }

        @Override
        public void mouseExited(MouseEvent e) {

        }
//^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
//XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
        }



