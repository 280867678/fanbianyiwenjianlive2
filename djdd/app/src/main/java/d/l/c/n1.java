package d.l.c;

import android.os.AsyncTask;

/* loaded from: classes.dex */
class n1 extends AsyncTask<String, Integer, Integer> {

    /* renamed from: a  reason: collision with root package name */
    r1 f10653a;

    /* renamed from: b  reason: collision with root package name */
    String f10654b;

    /* renamed from: c  reason: collision with root package name */
    String f10655c;

    /* renamed from: d  reason: collision with root package name */
    k1 f10656d;

    public n1(r1 r1Var, String str, String str2, k1 k1Var) {
        this.f10654b = str;
        this.f10655c = str2;
        this.f10653a = r1Var;
        this.f10656d = k1Var;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public Integer doInBackground(String... strArr) {
        return Integer.valueOf(o1.a(this.f10654b, this.f10655c, this.f10656d));
    }

    /* JADX INFO: Access modifiers changed from: protected */
    /* renamed from: a */
    public void onPostExecute(Integer num) {
        super.onPostExecute(num);
        r1 r1Var = this.f10653a;
        if (r1Var != null) {
            r1Var.a(num, this.f10656d);
        }
    }

    @Override // android.os.AsyncTask
    protected void onCancelled() {
        super.onCancelled();
        r1 r1Var = this.f10653a;
        if (r1Var != null) {
            r1Var.a(1, this.f10656d);
        }
    }
}
