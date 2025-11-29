package com.one.cucumber.widget;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.os.Build;
import android.os.Handler;
import android.os.Message;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.text.Spannable;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.Marquee;
import com.one.cucumber.p292ui.pay.vip.VipRechargeActivity;
import com.one.cucumber.p292ui.pay.wallet.WalletActivity;
import com.one.cucumber.p292ui.placard.PlacardInfoActivity;
import com.one.cucumber.utils.C10606a;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes4.dex */
public class MarqueeView extends RecyclerView {

    /* renamed from: a */
    Thread f37413a = null;

    /* renamed from: b */
    AtomicBoolean f37414b = new AtomicBoolean(false);

    /* renamed from: c */
    Handler f37415c;

    /* renamed from: com.one.cucumber.widget.MarqueeView$a */
    /* loaded from: classes4.dex */
    public interface AbstractC10952a {
        /* renamed from: a */
        void m35256a(Marquee marquee);
    }

    public MarqueeView(Context context) {
        super(context);
    }

    public MarqueeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MarqueeView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }

    @SuppressLint({"HandlerLeak"})
    /* renamed from: c */
    private void m35265c() {
        this.f37415c = new Handler() { // from class: com.one.cucumber.widget.MarqueeView.1
            @Override // android.os.Handler
            public void handleMessage(Message message) {
                super.handleMessage(message);
                if (message.what == 1) {
                    MarqueeView.this.scrollBy(1, 1);
                }
            }
        };
        if (this.f37413a == null) {
            this.f37413a = new Thread() { // from class: com.one.cucumber.widget.MarqueeView.2
                @Override // java.lang.Thread, java.lang.Runnable
                public void run() {
                    while (MarqueeView.this.f37414b.get()) {
                        try {
                            Thread.sleep(10L);
                        } catch (InterruptedException e) {
                            e.printStackTrace();
                        }
                        if (MarqueeView.this.f37415c == null) {
                            break;
                        }
                        Message obtainMessage = MarqueeView.this.f37415c.obtainMessage();
                        obtainMessage.what = 1;
                        obtainMessage.sendToTarget();
                    }
                    MarqueeView.this.f37415c = null;
                }
            };
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
    }

    /* renamed from: a */
    public void m35267a() {
        this.f37414b.set(true);
        m35265c();
        if (this.f37413a.getState() == Thread.State.RUNNABLE || this.f37413a.getState() == Thread.State.NEW) {
            this.f37413a.start();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // android.support.p022v7.widget.RecyclerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m35266b();
    }

    /* renamed from: b */
    public void m35266b() {
        this.f37414b.set(false);
        this.f37413a = null;
    }

    /* loaded from: classes4.dex */
    public static class InnerAdapter extends RecyclerView.Adapter<C10951b> {

        /* renamed from: a */
        private final List<Marquee> f37418a = new ArrayList();

        /* renamed from: b */
        private final int f37419b;

        /* renamed from: c */
        private final LayoutInflater f37420c;

        /* renamed from: d */
        private final Context f37421d;

        @Deprecated
        /* renamed from: a */
        public void m35264a(int i, boolean z) {
        }

        public InnerAdapter(Context context, List<Marquee> list) {
            if (list != null && list.size() > 0) {
                this.f37418a.addAll(list);
            }
            this.f37419b = this.f37418a.size();
            this.f37420c = LayoutInflater.from(context);
            this.f37421d = context;
        }

        @Deprecated
        public InnerAdapter(List<String> list, Context context) {
            if (list != null && list.size() > 0) {
                for (String str : list) {
                    Marquee marquee = new Marquee();
                    marquee.setType(0);
                    marquee.setTitle(str);
                    this.f37418a.add(marquee);
                }
            }
            this.f37419b = this.f37418a.size();
            this.f37420c = LayoutInflater.from(context);
            this.f37421d = context;
        }

        @AbstractC0208af
        /* renamed from: a */
        public C10951b onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
            return new C10951b(this.f37420c.inflate(C8607R.C8611layout.marquee_item, viewGroup, false));
        }

        @SuppressLint({"RecyclerView"})
        /* renamed from: a */
        public void onBindViewHolder(@AbstractC0208af C10951b bVar, int i) {
            Marquee marquee = this.f37418a.get(i % this.f37419b);
            int type = marquee.getType();
            bVar.f37428a.setTextColor(this.f37421d.getResources().getColor(C8607R.color.dd_marquee_color));
            bVar.f37428a.setTextSize(12.0f);
            bVar.f37428a.setMovementMethod(LinkMovementMethod.getInstance());
            if (type == 1) {
                bVar.f37428a.setText(m35262a(marquee));
            } else if (type == 2) {
                bVar.f37428a.setText(m35259b(marquee));
            } else if (type == 3) {
                bVar.f37428a.setText(m35258c(marquee));
            } else if (type != 4) {
                bVar.f37428a.setText(marquee.getTitle());
                bVar.f37428a.setMovementMethod(null);
            } else {
                bVar.f37428a.setText(m35257d(marquee));
            }
        }

        /* renamed from: a */
        private Spannable m35262a(final Marquee marquee) {
            String title = marquee.getTitle();
            Spannable.Factory factory = Spannable.Factory.getInstance();
            Spannable newSpannable = factory.newSpannable(title + "【查看详情】");
            newSpannable.setSpan(new AbstractC10950a() { // from class: com.one.cucumber.widget.MarqueeView.InnerAdapter.1
                @Override // android.text.style.ClickableSpan
                public void onClick(@AbstractC0208af View view) {
                    if (marquee != null) {
                        PlacardInfoActivity.m38216a(InnerAdapter.this.f37421d, marquee.getContent(), marquee.getTitle());
                    }
                }
            }, title.length(), newSpannable.length(), 33);
            return newSpannable;
        }

        /* renamed from: b */
        private Spannable m35259b(Marquee marquee) {
            String title = marquee.getTitle();
            Spannable.Factory factory = Spannable.Factory.getInstance();
            Spannable newSpannable = factory.newSpannable(title + "【立即购买】");
            newSpannable.setSpan(new AbstractC10950a() { // from class: com.one.cucumber.widget.MarqueeView.InnerAdapter.2
                @Override // android.text.style.ClickableSpan
                public void onClick(@AbstractC0208af View view) {
                    if (InnerAdapter.this.f37421d != null) {
                        VipRechargeActivity.m38389a(InnerAdapter.this.f37421d);
                    }
                }
            }, title.length(), newSpannable.length(), 33);
            return newSpannable;
        }

        /* renamed from: c */
        private Spannable m35258c(Marquee marquee) {
            String title = marquee.getTitle();
            Spannable.Factory factory = Spannable.Factory.getInstance();
            Spannable newSpannable = factory.newSpannable(title + "【立即购买】");
            newSpannable.setSpan(new AbstractC10950a() { // from class: com.one.cucumber.widget.MarqueeView.InnerAdapter.3
                @Override // android.text.style.ClickableSpan
                public void onClick(@AbstractC0208af View view) {
                    if (InnerAdapter.this.f37421d != null) {
                        WalletActivity.m38330a(InnerAdapter.this.f37421d);
                    }
                }
            }, title.length(), newSpannable.length(), 33);
            return newSpannable;
        }

        /* renamed from: d */
        private Spannable m35257d(final Marquee marquee) {
            String str = "恭喜 " + marquee.getUserName() + " 在 " + marquee.getGameCorpName() + " - ";
            String gameName = marquee.getGameName() == null ? "" : marquee.getGameName();
            Spannable.Factory factory = Spannable.Factory.getInstance();
            Spannable newSpannable = factory.newSpannable(str + gameName + (" 赢得 " + marquee.getWinMoney() + "元"));
            newSpannable.setSpan(new AbstractC10950a() { // from class: com.one.cucumber.widget.MarqueeView.InnerAdapter.4
                @Override // android.text.style.ClickableSpan
                public void onClick(@AbstractC0208af View view) {
                    if ((InnerAdapter.this.f37421d instanceof Activity) && marquee != null) {
                        C10606a.m36738a().m36736a((Activity) InnerAdapter.this.f37421d, marquee.getGameId(), marquee.getGameCorpId());
                    }
                }
            }, str.length(), str.length() + gameName.length(), 33);
            return newSpannable;
        }

        /* renamed from: com.one.cucumber.widget.MarqueeView$InnerAdapter$a */
        /* loaded from: classes4.dex */
        static abstract class AbstractC10950a extends ClickableSpan {
            AbstractC10950a() {
            }

            @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
            public void updateDrawState(@AbstractC0208af TextPaint textPaint) {
                textPaint.setColor(Color.parseColor("#0994FF"));
                textPaint.setUnderlineText(false);
            }
        }

        @Override // android.support.p022v7.widget.RecyclerView.Adapter
        public int getItemCount() {
            if (Build.VERSION.SDK_INT >= 23) {
                return Integer.MAX_VALUE;
            }
            return this.f37418a.size() * 100;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        /* renamed from: com.one.cucumber.widget.MarqueeView$InnerAdapter$b */
        /* loaded from: classes4.dex */
        public static class C10951b extends RecyclerView.ViewHolder {

            /* renamed from: a */
            TextView f37428a;

            public C10951b(View view) {
                super(view);
                this.f37428a = (TextView) view.findViewById(C8607R.C8610id.f27771tv);
            }
        }
    }
}
