package com.facebook.stetho.dumpapp;

import com.seven.movie.hotfix.pack.axmleditor.utils.NodeValue;
import org.apache.commons.cli.Option;
import org.apache.commons.cli.Options;
import org.seamless.xhtml.XHTMLElement;

/* loaded from: classes6.dex */
public class GlobalOptions {
    public final Option optionHelp = new Option(XHTMLElement.XPATH_PREFIX, "help", false, "Print this help");
    public final Option optionListPlugins = new Option("l", "list", false, "List available plugins");
    public final Option optionProcess = new Option("p", NodeValue.Application.process, true, "Specify target process");
    public final Options options = new Options();

    public GlobalOptions() {
        this.options.addOption(this.optionHelp);
        this.options.addOption(this.optionListPlugins);
        this.options.addOption(this.optionProcess);
    }
}
