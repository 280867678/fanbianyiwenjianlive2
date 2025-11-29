package p067e.p103c.p104a.p107e;

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.bean.GameHintBean;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.ObjUtil;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.h0 */
/* loaded from: classes.dex */
public class GameHintVHDelegate extends VHDelegateImpl<GameHintBean> {

    /* renamed from: g */
    public TextView f12428g;

    /* renamed from: b */
    public final void m10120b(View view) {
        this.f12428g = (TextView) view.findViewById(R.id.tv_hint);
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_game_hint;
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10120b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(GameHintBean gameHintBean, int i) {
        super.mo9233a((GameHintVHDelegate) gameHintBean, i);
        if (ObjUtil.m9224a(gameHintBean)) {
            String tips = gameHintBean.getTips();
            if (TextUtils.isEmpty(tips)) {
                this.f12428g.setText("");
            } else if (tips.contains("*")) {
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                int indexOf = tips.indexOf("*");
                spannableStringBuilder.append((CharSequence) tips.replaceAll("\\*", ""));
                spannableStringBuilder.setSpan(new ForegroundColorSpan(m9232b().getResources().getColor(R.color.color_ff4a4a)), indexOf, tips.length() - 1, 33);
                this.f12428g.setText(spannableStringBuilder);
            } else {
                this.f12428g.setText(tips);
            }
        }
    }
}
