package com.toad.jcchat.widgets;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.view.View;
import android.view.Window;
import com.toad.jcchat.C13465R;
import java.util.Map;

/* loaded from: classes5.dex */
public class BottomDialog extends Dialog {

    /* renamed from: a */
    Context f48306a;

    /* renamed from: b */
    AbstractC13966a f48307b;

    /* renamed from: c */
    public Map<String, Object> f48308c;

    /* renamed from: d */
    private int f48309d;

    /* loaded from: classes5.dex */
    public enum ITEM {
        ITEM1,
        ITEM2
    }

    /* renamed from: com.toad.jcchat.widgets.BottomDialog$a */
    /* loaded from: classes5.dex */
    public interface AbstractC13966a {
        /* renamed from: a */
        void mo25548a(ITEM item, int i, Map<String, Object> map);
    }

    public BottomDialog(@AbstractC0208af Context context, int i) {
        super(context, i);
    }

    public BottomDialog(@AbstractC0208af Context context, int i, AbstractC13966a aVar, Map<String, Object> map) {
        super(context, C13465R.style.jcchat_dialogBotton);
        this.f48306a = context;
        this.f48309d = i;
        this.f48307b = aVar;
        this.f48308c = map;
    }

    protected BottomDialog(@AbstractC0208af Context context, boolean z, @AbstractC0209ag DialogInterface.OnCancelListener onCancelListener) {
        super(context, z, onCancelListener);
    }

    /* renamed from: a */
    public void m25550a() {
        show();
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C13465R.C13469layout.jcchat_dialog_custom_layout);
        Window window = getWindow();
        window.setGravity(80);
        window.setWindowAnimations(C13465R.style.jcchat_main_menu_animStyle);
        window.setLayout(-1, -2);
        findViewById(C13465R.C13468id.tv_take_photo).setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.widgets.BottomDialog.1
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BottomDialog.this.dismiss();
                BottomDialog bottomDialog = BottomDialog.this;
                AbstractC13966a aVar = bottomDialog.f48307b;
                if (aVar != null) {
                    aVar.mo25548a(ITEM.ITEM1, bottomDialog.f48309d, BottomDialog.this.f48308c);
                }
            }
        });
        findViewById(C13465R.C13468id.tv_take_pic).setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.widgets.BottomDialog.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BottomDialog.this.dismiss();
                BottomDialog bottomDialog = BottomDialog.this;
                AbstractC13966a aVar = bottomDialog.f48307b;
                if (aVar != null) {
                    aVar.mo25548a(ITEM.ITEM2, bottomDialog.f48309d, BottomDialog.this.f48308c);
                }
            }
        });
        findViewById(C13465R.C13468id.tv_cancel).setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.widgets.BottomDialog.3
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                BottomDialog.this.dismiss();
            }
        });
    }
}
