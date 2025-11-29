package b.c.a.c;

import android.os.Bundle;
import android.text.Html;
import android.text.Spanned;
import android.text.method.LinkMovementMethod;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.junge.algorithmAide.MyApplication;
import com.junge.algorithmAide.R;

/* loaded from: classes.dex */
public class a extends Fragment {
    public View V;

    @Override // androidx.fragment.app.Fragment
    public View B(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.fragment_about, viewGroup, false);
        this.V = inflate;
        TextView textView = (TextView) inflate.findViewById(R.id.about_message);
        MyApplication.f2876c.getClass();
        Spanned fromHtml = Html.fromHtml(MyApplication.f2877d.getAbout());
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(fromHtml);
        return this.V;
    }
}
