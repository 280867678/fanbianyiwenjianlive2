package sakura.bottommenulibrary.bottompopfragmentmenu;

import android.content.Context;
import android.support.p025v4.content.ContextCompat;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;
import java.util.List;
import sakura.bottommenulibrary.C7434a;
import sakura.bottommenulibrary.bottompopfragmentmenu.MenuItem;

/* renamed from: sakura.bottommenulibrary.bottompopfragmentmenu.b */
/* loaded from: classes2.dex */
public class MenuItemAdapter extends BaseAdapter {

    /* renamed from: a */
    private Context f26477a;

    /* renamed from: b */
    private LayoutInflater f26478b;

    /* renamed from: c */
    private List<MenuItem> f26479c;

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return i;
    }

    public MenuItemAdapter(Context context, List<MenuItem> list) {
        this.f26477a = context;
        this.f26478b = LayoutInflater.from(context);
        this.f26479c = list;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f26479c.size();
    }

    @Override // android.widget.Adapter
    public Object getItem(int i) {
        if (i >= this.f26479c.size() || i < 0) {
            return null;
        }
        return this.f26479c.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f26478b.inflate(C7434a.C7439e.menu_item, (ViewGroup) null);
        }
        MenuItem aVar = this.f26479c.get(i);
        TextView textView = (TextView) view.findViewById(C7434a.C7438d.menu_item);
        textView.setText(aVar.m37a());
        if (this.f26479c.size() == 1) {
            textView.setBackgroundResource(C7434a.C7437c.bottom_menu_btn_selector);
        } else if (i == 0) {
            textView.setBackgroundResource(C7434a.C7437c.bottom_menu_top_btn_selector);
        } else if (i < this.f26479c.size() - 1) {
            textView.setBackgroundResource(C7434a.C7437c.bottom_menu_mid_btn_selector);
        } else {
            textView.setBackgroundResource(C7434a.C7437c.bottom_menu_bottom_btn_selector);
        }
        if (aVar.m36b() == MenuItem.EnumC7444a.COMMON) {
            textView.setTextColor(ContextCompat.m24399c(this.f26477a, C7434a.C7436b.bottom_menu_btn_text_commom_color));
        } else {
            textView.setTextColor(ContextCompat.m24399c(this.f26477a, C7434a.C7436b.bottom_menu_btn_text_stress_color));
        }
        return view;
    }
}
