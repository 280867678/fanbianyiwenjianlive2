package com.gen.p172mh.webapp_extensions.views.p178a;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.LinearLayoutManager;
import android.support.p022v7.widget.RecyclerView;
import com.gen.p172mh.webapp_extensions.C5201R;
import com.gen.p172mh.webapp_extensions.adapter.SheetAdapter;
import java.util.List;

/* renamed from: com.gen.mh.webapp_extensions.views.a.b */
/* loaded from: classes4.dex */
public class DialogC5519b extends Dialog {

    /* renamed from: a */
    private RecyclerView f16073a;

    /* renamed from: b */
    private SheetAdapter f16074b;

    /* renamed from: c */
    private List<String> f16075c;

    /* renamed from: d */
    private AbstractC5522c f16076d;

    /* renamed from: a */
    public void m51989a(AbstractC5522c cVar) {
        this.f16076d = cVar;
    }

    public DialogC5519b(@AbstractC0208af Context context) {
        super(context, C5201R.style.clear_dialog_theme);
    }

    @Override // android.app.Dialog
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C5201R.C5205layout.dialog_web_sdk_sheet);
        getWindow().setLayout(-1, -2);
        getWindow().setGravity(80);
        m51991a();
        m51987b();
        setCanceledOnTouchOutside(true);
    }

    /* renamed from: a */
    private void m51991a() {
        this.f16073a = (RecyclerView) findViewById(C5201R.C5204id.rv_recycler_content);
    }

    /* renamed from: b */
    private void m51987b() {
        this.f16073a.setLayoutManager(new LinearLayoutManager(getContext()));
        this.f16074b = new SheetAdapter();
        this.f16073a.setAdapter(this.f16074b);
        List<String> list = this.f16075c;
        if (list != null) {
            this.f16074b.m52286a(list);
        }
        this.f16074b.m52287a(new AbstractC5522c() { // from class: com.gen.mh.webapp_extensions.views.a.b.1
            @Override // com.gen.p172mh.webapp_extensions.views.p178a.AbstractC5522c
            /* renamed from: a */
            public void mo51986a() {
            }

            @Override // com.gen.p172mh.webapp_extensions.views.p178a.AbstractC5522c
            /* renamed from: a */
            public void mo51985a(int i, String str) {
                if (DialogC5519b.this.f16076d != null) {
                    DialogC5519b.this.f16076d.mo51985a(i, str);
                }
                DialogC5519b.this.dismiss();
            }
        });
        setOnCancelListener(new DialogInterface.OnCancelListener() { // from class: com.gen.mh.webapp_extensions.views.a.b.2
            @Override // android.content.DialogInterface.OnCancelListener
            public void onCancel(DialogInterface dialogInterface) {
                if (DialogC5519b.this.f16076d != null) {
                    DialogC5519b.this.f16076d.mo51986a();
                }
            }
        });
    }

    /* renamed from: a */
    public void m51988a(List<String> list) {
        if (list != null) {
            this.f16075c = list;
        }
        SheetAdapter sheetAdapter = this.f16074b;
        if (sheetAdapter != null) {
            sheetAdapter.m52286a(this.f16075c);
        }
    }
}
