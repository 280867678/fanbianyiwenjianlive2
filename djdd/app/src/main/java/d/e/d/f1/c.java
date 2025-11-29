package d.e.d.f1;

import android.media.audiofx.Equalizer;
import com.duoduo.util.f0;
import com.duoduo.util.k0;
import com.duoduo.util.n0;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: EqualizerMgr.java */
/* loaded from: classes.dex */
public class c {

    /* renamed from: d  reason: collision with root package name */
    private static c f8411d;

    /* renamed from: a  reason: collision with root package name */
    private Equalizer f8412a;

    /* renamed from: b  reason: collision with root package name */
    private int f8413b = -1;

    /* renamed from: c  reason: collision with root package name */
    private List<b> f8414c = new ArrayList();

    private c() {
    }

    public static c j() {
        if (f8411d == null) {
            f8411d = new c();
            f8411d.l();
        }
        return f8411d;
    }

    public static boolean k() {
        return f0.a("openEqualizer", false);
    }

    private void l() {
        m();
    }

    private void m() {
        String a2 = f0.a("CustomSoundEffect", (String) null);
        if (!k0.e(a2)) {
            try {
                JSONArray jSONArray = new JSONArray(a2);
                for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                    JSONObject jSONObject = jSONArray.getJSONObject(i2);
                    JSONArray jSONArray2 = (JSONArray) jSONObject.opt("list");
                    if (jSONArray2 != null) {
                        b bVar = new b();
                        bVar.a(jSONObject.optString("name"));
                        ArrayList arrayList = new ArrayList();
                        for (int i3 = 0; i3 < jSONArray2.length(); i3++) {
                            JSONObject jSONObject2 = jSONArray2.getJSONObject(i3);
                            f fVar = new f();
                            fVar.f8432c = (short) jSONObject2.optInt("band");
                            fVar.f8431b = (short) jSONObject2.optInt("hz");
                            fVar.f8430a = (short) jSONObject2.optInt("dp");
                            arrayList.add(fVar);
                        }
                        bVar.a(arrayList);
                        this.f8414c.add(bVar);
                    }
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    private void n() {
        JSONArray jSONArray = new JSONArray();
        for (int i2 = 0; i2 < this.f8414c.size(); i2++) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("name", this.f8414c.get(i2).b());
                JSONArray jSONArray2 = new JSONArray();
                List<f> a2 = this.f8414c.get(i2).a();
                for (int i3 = 0; i3 < a2.size(); i3++) {
                    JSONObject jSONObject2 = new JSONObject();
                    f fVar = a2.get(i3);
                    jSONObject2.put("dp", (int) fVar.f8430a);
                    jSONObject2.put("hz", fVar.f8431b);
                    jSONObject2.put("band", (int) fVar.f8432c);
                    jSONArray2.put(jSONObject2);
                }
                jSONObject.put("list", jSONArray2);
                jSONArray.put(jSONObject);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        f0.b("CustomSoundEffect", jSONArray.toString());
    }

    private void o() {
        n();
    }

    public List<f> a() {
        if (this.f8412a == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        short numberOfBands = this.f8412a.getNumberOfBands();
        for (short s = 0; s < numberOfBands; s = (short) (s + 1)) {
            this.f8412a.setBandLevel(s, (short) 0);
            arrayList.add(new f((short) 0, this.f8412a.getCenterFreq(s) / 1000, s));
        }
        a(false);
        b(0);
        return arrayList;
    }

    public void b(int i2) {
        if (this.f8413b != i2) {
            this.f8413b = i2;
            Equalizer equalizer = this.f8412a;
            if (equalizer != null) {
                equalizer.release();
            }
            this.f8412a = new Equalizer(0, i2);
            this.f8412a.setEnabled(true);
            List<f> e2 = e();
            for (short s = 0; s < e2.size(); s = (short) (s + 1)) {
                this.f8412a.setBandLevel(s, e2.get(s).f8430a);
            }
        }
    }

    public List<b> c() {
        return this.f8414c;
    }

    public Equalizer d() {
        return this.f8412a;
    }

    public List<f> e() {
        Equalizer equalizer = this.f8412a;
        if (equalizer == null) {
            return null;
        }
        short numberOfBands = equalizer.getNumberOfBands();
        ArrayList arrayList = new ArrayList();
        for (short s = 0; s < numberOfBands; s = (short) (s + 1)) {
            arrayList.add(new f((short) f0.a("seq" + ((int) s), 0), this.f8412a.getCenterFreq(s) / 1000, s));
        }
        return arrayList;
    }

    public short f() {
        Equalizer equalizer = this.f8412a;
        if (equalizer == null) {
            return (short) 0;
        }
        return equalizer.getBandLevelRange()[1];
    }

    public short g() {
        Equalizer equalizer = this.f8412a;
        if (equalizer == null) {
            return (short) 0;
        }
        return equalizer.getBandLevelRange()[0];
    }

    public List<String> h() {
        Equalizer equalizer = this.f8412a;
        if (equalizer == null) {
            return null;
        }
        short numberOfPresets = equalizer.getNumberOfPresets();
        ArrayList arrayList = new ArrayList();
        for (short s = 0; s < numberOfPresets; s = (short) (s + 1)) {
            arrayList.add(this.f8412a.getPresetName(s));
        }
        return arrayList;
    }

    public String i() {
        return f0.a("SelSoundEffect", "关闭");
    }

    public void a(short s) {
        Equalizer equalizer = this.f8412a;
        if (equalizer != null) {
            equalizer.usePreset(s);
        }
    }

    public List<f> b() {
        if (this.f8412a == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        short numberOfBands = this.f8412a.getNumberOfBands();
        for (short s = 0; s < numberOfBands; s = (short) (s + 1)) {
            arrayList.add(new f(this.f8412a.getBandLevel(s), this.f8412a.getCenterFreq(s) / 1000, s));
        }
        return arrayList;
    }

    public void a(short s, short s2) {
        Equalizer equalizer = this.f8412a;
        if (equalizer != null) {
            equalizer.setBandLevel(s, s2);
            f0.b("seq" + ((int) s), (int) s2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static String b(String str) {
        char c2;
        String lowerCase = str.toLowerCase();
        switch (lowerCase.hashCode()) {
            case -1039745817:
                if (lowerCase.equals("normal")) {
                    c2 = 0;
                    break;
                }
                c2 = 65535;
                break;
            case -9082819:
                if (lowerCase.equals("classical")) {
                    c2 = 1;
                    break;
                }
                c2 = 65535;
                break;
            case 111185:
                if (lowerCase.equals("pop")) {
                    c2 = '\b';
                    break;
                }
                c2 = 65535;
                break;
            case 3145593:
                if (lowerCase.equals("flat")) {
                    c2 = 3;
                    break;
                }
                c2 = 65535;
                break;
            case 3148808:
                if (lowerCase.equals("folk")) {
                    c2 = 4;
                    break;
                }
                c2 = 65535;
                break;
            case 3254967:
                if (lowerCase.equals("jazz")) {
                    c2 = 7;
                    break;
                }
                c2 = 65535;
                break;
            case 3506021:
                if (lowerCase.equals("rock")) {
                    c2 = '\t';
                    break;
                }
                c2 = 65535;
                break;
            case 95350707:
                if (lowerCase.equals("dance")) {
                    c2 = 2;
                    break;
                }
                c2 = 65535;
                break;
            case 725073518:
                if (lowerCase.equals("heavy metal")) {
                    c2 = 5;
                    break;
                }
                c2 = 65535;
                break;
            case 921654328:
                if (lowerCase.equals("hip hop")) {
                    c2 = 6;
                    break;
                }
                c2 = 65535;
                break;
            default:
                c2 = 65535;
                break;
        }
        switch (c2) {
            case 0:
                return "普通";
            case 1:
                return "古典";
            case 2:
                return "舞曲";
            case 3:
                return "扁平";
            case 4:
                return "民谣";
            case 5:
                return "重金属";
            case 6:
                return "嘻哈";
            case 7:
                return "爵士";
            case '\b':
                return "流行";
            case '\t':
                return "摇滚";
            default:
                return str;
        }
    }

    public void a(String str) {
        f0.b("SelSoundEffect", str);
    }

    public void a(b bVar) {
        if (bVar != null) {
            if (k0.e(bVar.b())) {
                n0.a("添加名字为空");
            }
            this.f8414c.add(bVar);
            o();
        }
    }

    public List<b> a(int i2, b bVar) {
        if (bVar == null) {
            return this.f8414c;
        }
        if (k0.e(bVar.b())) {
            n0.a("名字为空");
        }
        if (this.f8414c.size() > 0 && this.f8414c.size() > i2) {
            this.f8414c.set(i2, bVar);
            o();
        }
        return this.f8414c;
    }

    public List<b> a(int i2) {
        if (this.f8414c.size() > 0 && this.f8414c.size() > i2) {
            this.f8414c.remove(i2);
            o();
        }
        return this.f8414c;
    }

    public static void a(boolean z) {
        f0.b("openEqualizer", z);
    }
}
