package org.fourthline.cling.support.avtransport.callback;

import java.util.logging.Logger;
import org.fourthline.cling.controlpoint.ActionCallback;
import org.fourthline.cling.model.action.ActionInvocation;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.model.types.UnsignedIntegerFourBytes;

/* renamed from: org.fourthline.cling.support.avtransport.callback.Play */
/* loaded from: classes.dex */
public abstract class AbstractC21029Play extends ActionCallback {
    private static Logger log = Logger.getLogger(AbstractC21029Play.class.getName());

    public AbstractC21029Play(Service service) {
        this(new UnsignedIntegerFourBytes(0L), service, "1");
    }

    public AbstractC21029Play(Service service, String str) {
        this(new UnsignedIntegerFourBytes(0L), service, str);
    }

    public AbstractC21029Play(UnsignedIntegerFourBytes unsignedIntegerFourBytes, Service service) {
        this(unsignedIntegerFourBytes, service, "1");
    }

    public AbstractC21029Play(UnsignedIntegerFourBytes unsignedIntegerFourBytes, Service service, String str) {
        super(new ActionInvocation(service.getAction("Play")));
        getActionInvocation().setInput("InstanceID", unsignedIntegerFourBytes);
        getActionInvocation().setInput("Speed", str);
    }

    @Override // org.fourthline.cling.controlpoint.ActionCallback
    public void success(ActionInvocation actionInvocation) {
        log.fine("Execution successful");
    }
}
