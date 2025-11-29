package com.zzhoujay.richtext.parser;

import android.text.Spanned;
import android.widget.TextView;
import com.zzhoujay.markdown.MarkDown;

public class Markdown2SpannedParser implements SpannedParser {
    private TextView textView;

    public Markdown2SpannedParser(TextView textView2) {
        this.textView = textView2;
    }

    @Override // com.zzhoujay.richtext.parser.SpannedParser
    public Spanned parse(String str) {
        return MarkDown.fromMarkdown(str, null, this.textView);
    }
}
