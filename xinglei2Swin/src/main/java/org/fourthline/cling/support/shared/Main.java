package org.fourthline.cling.support.shared;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.io.PrintStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.io.Writer;
import java.lang.Thread.UncaughtExceptionHandler;
import java.util.logging.LogManager;
import javax.inject.Inject;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.SwingUtilities;
import org.fourthline.cling.support.shared.log.LogView$Presenter;
import org.seamless.swing.Application;
import org.seamless.swing.logging.LogMessage;
import org.seamless.swing.logging.LoggingHandler;

public abstract class Main implements ShutdownHandler, UncaughtExceptionHandler {
    protected final JFrame errorWindow = new JFrame();
    protected boolean isRegularShutdown;
    @Inject
    LogView$Presenter logPresenter;
    protected final LoggingHandler loggingHandler = new LoggingHandler() {
        protected void log(LogMessage logMessage) {
            Main.this.logPresenter.pushMessage(logMessage);
        }
    };

    protected abstract String getAppName();

    public void init() {
        /* JADX: method processing error */
/*
Error: jadx.core.utils.exceptions.DecodeException: Load method exception: null in method: org.fourthline.cling.support.shared.Main.init():void
	at jadx.core.dex.nodes.MethodNode.load(MethodNode.java:116)
	at jadx.core.dex.nodes.ClassNode.load(ClassNode.java:249)
	at jadx.core.ProcessClass.process(ProcessClass.java:31)
	at jadx.api.JadxDecompiler.processClass(JadxDecompiler.java:323)
	at jadx.api.JavaClass.decompile(JavaClass.java:62)
	at jadx.api.JadxDecompiler.lambda$appendSourcesSave$0(JadxDecompiler.java:226)
Caused by: java.lang.NullPointerException
*/
        /*
        r0 = this;
        r0 = org.seamless.util.OS.checkForMac();
        if (r0 == 0) goto L_0x000d;
        r0 = r4.getAppName();
        org.fourthline.cling.support.shared.NewPlatformApple.setup(r4, r0);
        r0 = javax.swing.UIManager.getSystemLookAndFeelClassName();
        javax.swing.UIManager.setLookAndFeel(r0);
        goto L_0x0016;
        r0 = r4.errorWindow;
        r1 = new java.awt.Dimension;
        r2 = 900; // 0x384 float:1.261E-42 double:4.447E-321;
        r3 = 400; // 0x190 float:5.6E-43 double:1.976E-321;
        r1.<init>(r2, r3);
        r0.setPreferredSize(r1);
        r0 = r4.errorWindow;
        r1 = new org.fourthline.cling.support.shared.Main$2;
        r1.<init>();
        r0.addWindowListener(r1);
        java.lang.Thread.setDefaultUncaughtExceptionHandler(r4);
        r0 = java.lang.Runtime.getRuntime();
        r1 = new org.fourthline.cling.support.shared.Main$3;
        r1.<init>();
        r0.addShutdownHook(r1);
        r0 = "java.util.logging.config.file";
        r0 = java.lang.System.getProperty(r0);
        if (r0 != 0) goto L_0x0051;
        r0 = 1;
        r0 = new java.util.logging.Handler[r0];
        r1 = 0;
        r2 = r4.loggingHandler;
        r0[r1] = r2;
        org.seamless.util.logging.LoggingUtil.resetRootHandler(r0);
        goto L_0x0060;
        r0 = java.util.logging.LogManager.getLogManager();
        r1 = "";
        r0 = r0.getLogger(r1);
        r1 = r4.loggingHandler;
        r0.addHandler(r1);
        return;
        */
        throw new UnsupportedOperationException("Method not decompiled: org.fourthline.cling.support.shared.Main.init():void");
    }

    public void shutdown() {
        this.isRegularShutdown = true;
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                Main.this.errorWindow.dispose();
            }
        });
    }

    public void uncaughtException(Thread thread, final Throwable th) {
        PrintStream printStream = System.err;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("In thread '");
        stringBuilder.append(thread);
        stringBuilder.append("' uncaught exception: ");
        stringBuilder.append(th);
        printStream.println(stringBuilder.toString());
        th.printStackTrace(System.err);
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                Main.this.errorWindow.getContentPane().removeAll();
                JTextArea jTextArea = new JTextArea();
                jTextArea.setEditable(false);
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("An exceptional error occurred!\nYou can try to continue or exit the application.\n\n");
                stringBuilder.append("Please tell us about this here:\nhttp://www.4thline.org/projects/mailinglists-cling.html\n\n");
                stringBuilder.append("-------------------------------------------------------------------------------------------------------------\n\n");
                Writer stringWriter = new StringWriter();
                th.printStackTrace(new PrintWriter(stringWriter));
                stringBuilder.append(stringWriter.toString());
                jTextArea.setText(stringBuilder.toString());
                Main.this.errorWindow.getContentPane().add(new JScrollPane(jTextArea), "Center");
                JButton jButton = new JButton("Exit Application");
                jButton.addActionListener(new ActionListener() {
                    public void actionPerformed(ActionEvent actionEvent) {
                        System.exit(1);
                    }
                });
                Main.this.errorWindow.getContentPane().add(jButton, "South");
                Main.this.errorWindow.pack();
                Application.center(Main.this.errorWindow);
                jTextArea.setCaretPosition(0);
                Main.this.errorWindow.setVisible(true);
            }
        });
    }

    protected void removeLoggingHandler() {
        LogManager.getLogManager().getLogger("").removeHandler(this.loggingHandler);
    }
}
