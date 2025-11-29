package org.w3c.dom.p601ls;

import org.w3c.dom.Document;
import org.w3c.dom.events.Event;

/* renamed from: org.w3c.dom.ls.LSLoadEvent */
/* loaded from: classes.dex */
public interface LSLoadEvent extends Event {
    LSInput getInput();

    Document getNewDocument();
}
