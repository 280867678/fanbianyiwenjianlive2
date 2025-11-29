package com.niming.weipa.p298ui.exchange;

import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.CallSuper;
import androidx.annotation.UiThread;
import butterknife.Unbinder;
import butterknife.internal.DebouncingOnClickListener;
import butterknife.internal.Utils;
import com.niming.framework.widget.TitleView;
import com.wechat.gogogo_0423.R;

/* renamed from: com.niming.weipa.ui.exchange.ExchangeCentreActivity_ViewBinding */
/* loaded from: classes2.dex */
public class ExchangeCentreActivity_ViewBinding implements Unbinder {

    /* renamed from: b */
    private ExchangeCentreActivity f29631b;

    /* renamed from: c */
    private View f29632c;

    @UiThread
    public ExchangeCentreActivity_ViewBinding(ExchangeCentreActivity exchangeCentreActivity) {
        this(exchangeCentreActivity, exchangeCentreActivity.getWindow().getDecorView());
    }

    @UiThread
    public ExchangeCentreActivity_ViewBinding(final ExchangeCentreActivity exchangeCentreActivity, View view) {
        this.f29631b = exchangeCentreActivity;
        exchangeCentreActivity.titleView = (TitleView) Utils.m34300b(view, R.id.title_view, "field 'titleView'", TitleView.class);
        exchangeCentreActivity.exchangeCode = (EditText) Utils.m34300b(view, R.id.exchange_code, "field 'exchangeCode'", EditText.class);
        exchangeCentreActivity.tvExchangeCode = (TextView) Utils.m34300b(view, R.id.tv_exchange_code, "field 'tvExchangeCode'", TextView.class);
        exchangeCentreActivity.tvExchangeValue = (TextView) Utils.m34300b(view, R.id.tv_exchange_value, "field 'tvExchangeValue'", TextView.class);
        exchangeCentreActivity.tvExchangeStatus = (TextView) Utils.m34300b(view, R.id.tv_exchange_status, "field 'tvExchangeStatus'", TextView.class);
        exchangeCentreActivity.llExchangeInfo = (LinearLayout) Utils.m34300b(view, R.id.ll_exchange_info, "field 'llExchangeInfo'", LinearLayout.class);
        View a = Utils.m34304a(view, (int) R.id.tv_exchange, "field 'tvExchange' and method 'onViewClicked'");
        exchangeCentreActivity.tvExchange = (TextView) Utils.m34298c(a, R.id.tv_exchange, "field 'tvExchange'", TextView.class);
        this.f29632c = a;
        a.setOnClickListener(new DebouncingOnClickListener() { // from class: com.niming.weipa.ui.exchange.ExchangeCentreActivity_ViewBinding.1
            @Override // butterknife.internal.DebouncingOnClickListener
            public void doClick(View view2) {
                exchangeCentreActivity.onViewClicked();
            }
        });
    }

    @Override // butterknife.Unbinder
    @CallSuper
    public void unbind() {
        ExchangeCentreActivity exchangeCentreActivity = this.f29631b;
        if (exchangeCentreActivity != null) {
            this.f29631b = null;
            exchangeCentreActivity.titleView = null;
            exchangeCentreActivity.exchangeCode = null;
            exchangeCentreActivity.tvExchangeCode = null;
            exchangeCentreActivity.tvExchangeValue = null;
            exchangeCentreActivity.tvExchangeStatus = null;
            exchangeCentreActivity.llExchangeInfo = null;
            exchangeCentreActivity.tvExchange = null;
            this.f29632c.setOnClickListener(null);
            this.f29632c = null;
            return;
        }
        throw new IllegalStateException("Bindings already cleared.");
    }
}
