package b.c.a.b;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import b.c.a.d.b;
import com.junge.algorithmAide.R;
import java.util.List;

/* loaded from: classes.dex */
public class a extends ArrayAdapter {

    /* renamed from: b  reason: collision with root package name */
    public int f2597b;

    /* renamed from: c  reason: collision with root package name */
    public boolean f2598c = true;

    /* renamed from: d  reason: collision with root package name */
    public boolean f2599d = true;

    public a(Context context, int i, List<b> list) {
        super(context, i, list);
        this.f2597b = i;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        b bVar = (b) getItem(i);
        View inflate = LayoutInflater.from(getContext()).inflate(this.f2597b, viewGroup, false);
        ImageView imageView = (ImageView) inflate.findViewById(R.id.IamgeView_List);
        int i2 = bVar.f2619f;
        if (i2 == 0) {
            imageView.setImageResource(bVar.f2616c);
        } else if (i2 == 1) {
            imageView.setImageDrawable(bVar.f2618e);
        }
        if (!this.f2599d) {
            imageView.setVisibility(8);
        }
        TextView textView = (TextView) inflate.findViewById(R.id.TextView_List);
        textView.setText(bVar.f2614a);
        int i3 = bVar.f2620g;
        if (i3 != 0) {
            textView.setTextColor(i3);
        }
        TextView textView2 = (TextView) inflate.findViewById(R.id.TextView_List_vice);
        textView2.setText(bVar.f2615b);
        if (!this.f2598c) {
            textView2.setVisibility(8);
        }
        return inflate;
    }
}
