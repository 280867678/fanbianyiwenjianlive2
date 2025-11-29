package p067e.p103c.p104a.p108f;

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
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import me.pzyhe.gdlrup.R;
import p067e.p103c.p104a.p113k.LogUtil;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p136e.p147g.TagAdapter;

/* renamed from: e.c.a.f.k0 */
/* loaded from: classes.dex */
public class SelectTagsDialog extends Dialog implements View.OnClickListener {

    /* renamed from: b */
    public List<String> f12791b;

    /* renamed from: c */
    public String f12792c;

    /* renamed from: d */
    public AbstractC4140b f12793d;

    /* renamed from: e */
    public List<String> f12794e;

    /* compiled from: SelectTagsDialog.java */
    /* renamed from: e.c.a.f.k0$a */
    /* loaded from: classes.dex */
    public class C4139a extends TagAdapter<String> {

        /* renamed from: c */
        public final /* synthetic */ TagFlowLayout f12795c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4139a(List list, TagFlowLayout tagFlowLayout) {
            super(list);
            this.f12795c = tagFlowLayout;
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public View mo9012a(FlowLayout flowLayout, int i, String str) {
            TextView textView = (TextView) LayoutInflater.from(SelectTagsDialog.this.getContext()).inflate(R.layout.item_tag, (ViewGroup) this.f12795c, false);
            textView.setText(String.format("# %s", str));
            return textView;
        }
    }

    /* compiled from: SelectTagsDialog.java */
    /* renamed from: e.c.a.f.k0$b */
    /* loaded from: classes.dex */
    public interface AbstractC4140b {
        /* renamed from: a */
        void mo9903a(List<String> list, String str);
    }

    public SelectTagsDialog(@NonNull Context context, List<String> list) {
        this(context, (int) R.style.SlideDialog);
        this.f12791b = list;
        this.f12794e = new ArrayList();
    }

    /* renamed from: a */
    public final void m9907a() {
        try {
            Window window = getWindow();
            if (window != null) {
                if (window.getAttributes() != null) {
                    WindowManager.LayoutParams attributes = window.getAttributes();
                    attributes.width = -1;
                    attributes.height = DpUtil.m9101a(getContext(), 400);
                    attributes.gravity = 80;
                    window.setAttributes(attributes);
                }
                m9906a((TagFlowLayout) window.findViewById(R.id.layout_tags), this.f12791b);
                ((TextView) window.findViewById(R.id.tv_confirm)).setOnClickListener(this);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        try {
            if (this.f12793d != null) {
                this.f12793d.mo9903a(this.f12794e, this.f12792c);
            }
            dismiss();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.dialog_select_tags);
        m9907a();
        LogUtil.m9410a("BL_DIALOG_SELECT_TAG");
    }

    public void setConfirmListener(AbstractC4140b bVar) {
        this.f12793d = bVar;
    }

    public SelectTagsDialog(@NonNull Context context, int i) {
        super(context, i);
    }

    /* renamed from: a */
    public final void m9906a(TagFlowLayout tagFlowLayout, final List<String> list) {
        if (list != null && !list.isEmpty()) {
            tagFlowLayout.setAdapter(new C4139a(list, tagFlowLayout));
            tagFlowLayout.setOnSelectListener(new TagFlowLayout.AbstractC0917b() { // from class: e.c.a.f.m
                @Override // com.comod.baselib.view.tag.TagFlowLayout.AbstractC0917b
                /* renamed from: a */
                public final void mo9898a(Set set) {
                    SelectTagsDialog.this.m9905a(list, set);
                }
            });
        }
    }

    /* renamed from: a */
    public /* synthetic */ void m9905a(List list, Set set) {
        ArrayList arrayList = new ArrayList(set);
        if (!arrayList.isEmpty()) {
            if (!this.f12794e.isEmpty()) {
                this.f12794e.clear();
            }
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < arrayList.size(); i++) {
                String str = (String) list.get(((Integer) arrayList.get(i)).intValue());
                this.f12794e.add(str);
                if (i < arrayList.size() - 1) {
                    sb.append(str);
                    sb.append(",");
                } else {
                    sb.append(str);
                }
            }
            this.f12792c = sb.toString();
            return;
        }
        this.f12792c = "";
    }
}
