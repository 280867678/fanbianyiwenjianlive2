package tencent.p800z1;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import java.util.Objects;
import tencent.p676v1.C5708a;
import tencent.p707w1.TxtFileMsg;
import tencent.p738x1.ILoadListener;
import tencent.p738x1.ITxtTask;
import tencent.p769y1.PageParam;
import tencent.p769y1.PaintContext;
import tencent.p769y1.TxtConfig;
import tencent.p769y1.TxtReaderContext;

/* renamed from: tencent.z1.f */
/* loaded from: classes.dex */
public class TxtConfigInitTask implements ITxtTask {
    /* renamed from: b */
    public static void m438b(PaintContext lVar, TxtConfig pVar) {
        lVar.f26204a.setTextSize(pVar.f26219b);
        lVar.f26204a.setFakeBoldText(pVar.f26226i.booleanValue());
        lVar.f26204a.setTextAlign(Paint.Align.LEFT);
        lVar.f26204a.setColor(pVar.f26220c);
        lVar.f26204a.setAntiAlias(true);
        lVar.f26207d.setTextSize(pVar.f26219b);
        lVar.f26207d.setColor(pVar.f26222e);
        lVar.f26207d.setTextAlign(Paint.Align.LEFT);
        lVar.f26207d.setAntiAlias(true);
        lVar.f26205b.setTextSize(pVar.f26219b);
        lVar.f26205b.setColor(pVar.f26223f);
        lVar.f26205b.setTextAlign(Paint.Align.LEFT);
        lVar.f26205b.setAntiAlias(true);
        lVar.f26206c.setColor(pVar.f26224g);
        lVar.f26206c.setAntiAlias(true);
        lVar.f26204a.setFakeBoldText(pVar.f26226i.booleanValue());
        lVar.f26204a.setTypeface(null);
    }

    @Override // tencent.p738x1.ITxtTask
    /* renamed from: a */
    public void mo437a(ILoadListener cVar, TxtReaderContext sVar) {
        int i;
        C5708a.m2888j0("TxtConfigInitTask", "do TxtConfigInit");
        cVar.mo801c("start init settings in TxtConfigInitTask");
        TxtConfig d = sVar.m764d();
        Context context = sVar.f26233a;
        int i2 = TxtConfig.f26215l;
        int i3 = 0;
        context.getSharedPreferences("TxtConfig", 0).getBoolean("IS_SHOW_NOTE", true);
        Objects.requireNonNull(d);
        sVar.f26233a.getSharedPreferences("TxtConfig", 0).getBoolean("CAN_PRESS_SELECT", true);
        d.f26220c = sVar.f26233a.getSharedPreferences("TxtConfig", 0).getInt("TEXT_COLOR", -16777216);
        d.f26219b = sVar.f26233a.getSharedPreferences("TxtConfig", 0).getInt("TEXT_SIZE ", 50);
        d.f26221d = sVar.f26233a.getSharedPreferences("TxtConfig", 0).getInt("BACKGROUND_COLOR", -1);
        d.f26222e = sVar.f26233a.getSharedPreferences("TxtConfig", 0).getInt("TEXT_COLOR", -16777216);
        d.f26223f = sVar.f26233a.getSharedPreferences("TxtConfig", 0).getInt("SELECTED_TEXT_COLOR", TxtConfig.f26215l);
        d.f26224g = sVar.f26233a.getSharedPreferences("TxtConfig", 0).getInt("SLIDER_COLOR", TxtConfig.f26216m);
        d.f26226i = Boolean.valueOf(sVar.f26233a.getSharedPreferences("TxtConfig", 0).getBoolean("BOLD ", false));
        int i4 = sVar.f26233a.getSharedPreferences("TxtConfig", 0).getInt("PAGE_SWITCH_SYPE_MODE ", 1);
        if (!(i4 == 1 || i4 == 2 || i4 == 3)) {
            i4 = 1;
        }
        d.f26218a = i4;
        d.f26227j = Boolean.valueOf(sVar.f26233a.getSharedPreferences("TxtConfig", 0).getBoolean("SHOW_SPECIAL_CHAR ", true));
        d.f26225h = Boolean.valueOf(sVar.f26233a.getSharedPreferences("TxtConfig", 0).getBoolean("PAGE_VERTICAL_MODE ", false));
        sVar.f26233a.getSharedPreferences("TxtConfig", 0).getInt("PAGE_SWITCH_DURATION", 400);
        Bitmap bitmap = sVar.f26242j.f26180b;
        if (bitmap != null) {
            bitmap.recycle();
        }
        PageParam kVar = sVar.f26235c;
        sVar.f26242j.f26180b = C5708a.m2924J(d.f26221d, kVar.f26202j, kVar.f26203k);
        PageParam kVar2 = sVar.f26235c;
        int i5 = sVar.m764d().f26219b + kVar2.f26198f;
        float f = i5;
        kVar2.f26201i = f;
        if (!sVar.m764d().f26225h.booleanValue()) {
            kVar2.f26200h = (kVar2.f26202j - kVar2.f26193a) - kVar2.f26196d;
            kVar2.f26201i = f;
            kVar2.f26199g = (((((kVar2.f26203k - kVar2.f26195c) - kVar2.f26194b) - sVar.m764d().f26219b) - 2) / i5) + 1;
        } else {
            kVar2.f26200h = f;
            kVar2.f26201i = (kVar2.f26203k - kVar2.f26195c) - kVar2.f26194b;
            kVar2.f26199g = (((((kVar2.f26202j - kVar2.f26193a) - kVar2.f26196d) - sVar.m764d().f26219b) - 2) / i5) + 1;
        }
        kVar2.f26193a = 20;
        kVar2.f26198f = 30;
        kVar2.f26196d = 20;
        kVar2.f26195c = 20;
        kVar2.f26194b = 20;
        kVar2.f26197e = 20;
        TxtFileMsg jVar = sVar.f26236d;
        if (jVar != null) {
            i3 = jVar.f23198c;
            i = jVar.f23199d;
        } else {
            i = 0;
        }
        m438b(sVar.m765c(), sVar.m764d());
        new TxtPageLoadTask(i3, i).mo437a(cVar, sVar);
    }
}
