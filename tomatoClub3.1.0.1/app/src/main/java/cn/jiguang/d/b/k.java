package cn.jiguang.d.b;

/* loaded from: classes.dex */
final class k {
    String a;
    int b;

    public k(String str) {
        int indexOf = str.indexOf(58);
        if (indexOf != -1) {
            this.a = str.substring(0, indexOf);
            if (j.c(this.a)) {
                String substring = str.substring(indexOf + 1);
                try {
                    this.b = Integer.parseInt(substring);
                    if (this.b == 0) {
                        throw new Exception("Invalid port - 0");
                    }
                } catch (Exception unused) {
                    throw new Exception("Invalid port - " + substring);
                }
            } else {
                throw new Exception("Invalid ip - " + this.a);
            }
        } else {
            throw new Exception("Port is needed for a valid address, split by :");
        }
    }

    public final String toString() {
        return this.a + ":" + this.b;
    }
}
