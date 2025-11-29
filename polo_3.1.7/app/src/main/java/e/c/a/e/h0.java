package e.c.a.e;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.GameHintBean;
import e.f.a.b.d;
import e.f.a.d.a0;
import me.pzyhe.gdlrup.R;

/* compiled from: GameHintVHDelegate.java */
/* loaded from: classes.dex */
public class h0 extends d<GameHintBean> {

    /* renamed from: g  reason: collision with root package name */
    public TextView f8126g;

    public final void b(View view) {
        this.f8126g = (TextView) view.findViewById(R.id.tv_hint);
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_game_hint;
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(GameHintBean gameHintBean, int i2) {
        super.a((h0) gameHintBean, i2);
        if (a0.a(gameHintBean)) {
            String tips = gameHintBean.getTips();
            if (TextUtils.isEmpty(tips)) {
                this.f8126g.setText("");
            } else if (tips.contains("*")) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int indexOf = tips.indexOf("*");
                spannableStringBuilder.append((CharSequence) tips.replaceAll("\\*", ""));
                spannableStringBuilder.setSpan(new ForegroundColorSpan(b().getResources().getColor(R.color.color_ff4a4a)), indexOf, tips.length() - 1, 33);
                this.f8126g.setText(spannableStringBuilder);
            } else {
                this.f8126g.setText(tips);
            }
        }
    }
}
