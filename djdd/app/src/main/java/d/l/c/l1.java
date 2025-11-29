package d.l.c;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

/* loaded from: classes.dex */
class l1 {

    /* renamed from: a  reason: collision with root package name */
    private StringBuilder f10554a;

    /* renamed from: b  reason: collision with root package name */
    private File f10555b;

    public void a() {
        try {
            FileWriter fileWriter = new FileWriter(this.f10555b, true);
            fileWriter.write(this.f10554a.toString());
            fileWriter.flush();
            fileWriter.close();
            this.f10554a.delete(0, this.f10554a.length());
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public void a(k1 k1Var) {
        StringBuilder sb = this.f10554a;
        sb.append(k1Var.f10519a + "\t");
        StringBuilder sb2 = this.f10554a;
        sb2.append(k1Var.f10520b + "\t" + k1Var.f10521c);
        this.f10554a.append("\r\n");
    }
}
