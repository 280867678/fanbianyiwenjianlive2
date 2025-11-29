package e.c.a.f;

import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.support.annotation.NonNull;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.TextView;
import com.comod.baselib.view.tag.FlowLayout;
import com.comod.baselib.view.tag.TagFlowLayout;
import e.c.a.k.v;
import e.f.a.d.n;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import me.pzyhe.gdlrup.R;

/* compiled from: SelectTagsDialog.java */
/* loaded from: classes.dex */
public class k0 extends Dialog implements View.OnClickListener {

    /* renamed from: b  reason: collision with root package name */
    public List<String> f8377b;

    /* renamed from: c  reason: collision with root package name */
    public String f8378c;

    /* renamed from: d  reason: collision with root package name */
    public b f8379d;

    /* renamed from: e  reason: collision with root package name */
    public List<String> f8380e;

    /* compiled from: SelectTagsDialog.java */
    /* loaded from: classes.dex */
    public class a extends e.f.a.e.g.a<String> {

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ TagFlowLayout f8381c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(List list, TagFlowLayout tagFlowLayout) {
            super(list);
            this.f8381c = tagFlowLayout;
        }

        public View a(FlowLayout flowLayout, int i2, String str) {
            TextView textView = (TextView) LayoutInflater.from(k0.this.getContext()).inflate(R.layout.item_tag, (ViewGroup) this.f8381c, false);
            textView.setText(String.format("# %s", str));
            return textView;
        }
    }

    /* compiled from: SelectTagsDialog.java */
    /* loaded from: classes.dex */
    public interface b {
        void a(List<String> list, String str);
    }

    public k0(@NonNull Context context, List<String> list) {
        this(context, (int) R.style.SlideDialog);
        this.f8377b = list;
        this.f8380e = new ArrayList();
    }

    public final void a() {
        try {
            Window window = getWindow();
            if (window != null) {
                if (window.getAttributes() != null) {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.width = -1;
                    attributes.height = n.a(getContext(), 400);
                    attributes.gravity = 80;
                    window.setAttributes(attributes);
                }
                a((TagFlowLayout) window.findViewById(R.id.layout_tags), this.f8377b);
                ((TextView) window.findViewById(R.id.tv_confirm)).setOnClickListener(this);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            if (this.f8379d != null) {
                this.f8379d.a(this.f8380e, this.f8378c);
            }
            dismiss();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_select_tags);
        a();
        v.a("BL_DIALOG_SELECT_TAG");
    }

    public void setConfirmListener(b bVar) {
        this.f8379d = bVar;
    }

    public k0(@NonNull Context context, int i2) {
        super(context, i2);
    }

    public final void a(TagFlowLayout tagFlowLayout, final List<String> list) {
        if (list != null && !list.isEmpty()) {
            tagFlowLayout.setAdapter(new a(list, tagFlowLayout));
            tagFlowLayout.setOnSelectListener(new TagFlowLayout.b() { // from class: e.c.a.f.m
                @Override // com.comod.baselib.view.tag.TagFlowLayout.b
                public final void a(Set set) {
                    k0.this.a(list, set);
                }
            });
        }
    }

    public /* synthetic */ void a(List list, Set set) {
        ArrayList arrayList = new ArrayList(set);
        if (!arrayList.isEmpty()) {
            if (!this.f8380e.isEmpty()) {
                this.f8380e.clear();
            }
            StringBuilder sb = new StringBuilder();
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                String str = (String) list.get(((Integer) arrayList.get(i2)).intValue());
                this.f8380e.add(str);
                if (i2 < arrayList.size() - 1) {
                    sb.append(str);
                    sb.append(",");
                } else {
                    sb.append(str);
                }
            }
            this.f8378c = sb.toString();
            return;
        }
        this.f8378c = "";
    }
}
