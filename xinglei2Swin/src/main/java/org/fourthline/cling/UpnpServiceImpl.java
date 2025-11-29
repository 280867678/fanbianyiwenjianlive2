package org.fourthline.cling;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.enterprise.inject.Alternative;
import org.fourthline.cling.controlpoint.ControlPoint;
import org.fourthline.cling.controlpoint.ControlPointImpl;
import org.fourthline.cling.protocol.ProtocolFactory;
import org.fourthline.cling.protocol.ProtocolFactoryImpl;
import org.fourthline.cling.registry.Registry;
import org.fourthline.cling.registry.RegistryImpl;
import org.fourthline.cling.registry.RegistryListener;
import org.fourthline.cling.transport.Router;
import org.fourthline.cling.transport.RouterImpl;
import org.seamless.util.Exceptions;

@Alternative
public class UpnpServiceImpl implements UpnpService {
    private static Logger log = Logger.getLogger(UpnpServiceImpl.class.getName());
    protected final UpnpServiceConfiguration configuration;
    protected final ControlPoint controlPoint;
    protected final ProtocolFactory protocolFactory;
    protected final Registry registry;
    protected final Router router;

    public UpnpServiceImpl() {
        this(new DefaultUpnpServiceConfiguration(), new RegistryListener[0]);
    }

    public UpnpServiceImpl(RegistryListener... registryListenerArr) {
        this(new DefaultUpnpServiceConfiguration(), registryListenerArr);
    }

    public UpnpServiceImpl(UpnpServiceConfiguration upnpServiceConfiguration, RegistryListener... registryListenerArr) {
        this.configuration = upnpServiceConfiguration;
        log.info(">>> Starting UPnP service...");
        upnpServiceConfiguration = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Using configuration: ");
        stringBuilder.append(getConfiguration().getClass().getName());
        upnpServiceConfiguration.info(stringBuilder.toString());
        this.protocolFactory = createProtocolFactory();
        this.registry = createRegistry(this.protocolFactory);
        for (RegistryListener addListener : registryListenerArr) {
            this.registry.addListener(addListener);
        }
        this.router = createRouter(this.protocolFactory, this.registry);
        try {
            this.router.enable();
            this.controlPoint = createControlPoint(this.protocolFactory, this.registry);
            log.info("<<< UPnP service started successfully");
        } catch (UpnpServiceConfiguration upnpServiceConfiguration2) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Enabling network router failed: ");
            stringBuilder.append(upnpServiceConfiguration2);
            throw new RuntimeException(stringBuilder.toString(), upnpServiceConfiguration2);
        }
    }

    protected ProtocolFactory createProtocolFactory() {
        return new ProtocolFactoryImpl(this);
    }

    protected Registry createRegistry(ProtocolFactory protocolFactory) {
        return new RegistryImpl(this);
    }

    protected Router createRouter(ProtocolFactory protocolFactory, Registry registry) {
        return new RouterImpl(getConfiguration(), protocolFactory);
    }

    protected ControlPoint createControlPoint(ProtocolFactory protocolFactory, Registry registry) {
        return new ControlPointImpl(getConfiguration(), protocolFactory, registry);
    }

    public UpnpServiceConfiguration getConfiguration() {
        return this.configuration;
    }

    public ControlPoint getControlPoint() {
        return this.controlPoint;
    }

    public ProtocolFactory getProtocolFactory() {
        return this.protocolFactory;
    }

    public Registry getRegistry() {
        return this.registry;
    }

    public Router getRouter() {
        return this.router;
    }

    public synchronized void shutdown() {
        shutdown(false);
    }

    protected void shutdown(boolean z) {
        Runnable upnpServiceImpl$1 = new UpnpServiceImpl$1(this);
        if (z) {
            new Thread(upnpServiceImpl$1).start();
        } else {
            upnpServiceImpl$1.run();
        }
    }

    protected void shutdownRegistry() {
        getRegistry().shutdown();
    }

    protected void shutdownRouter() {
        try {
            getRouter().shutdown();
        } catch (Throwable e) {
            Throwable unwrap = Exceptions.unwrap(e);
            Logger logger;
            Level level;
            StringBuilder stringBuilder;
            if (unwrap instanceof InterruptedException) {
                logger = log;
                level = Level.INFO;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Router shutdown was interrupted: ");
                stringBuilder.append(e);
                logger.log(level, stringBuilder.toString(), unwrap);
                return;
            }
            logger = log;
            level = Level.SEVERE;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Router error on shutdown: ");
            stringBuilder.append(e);
            logger.log(level, stringBuilder.toString(), unwrap);
        }
    }

    protected void shutdownConfiguration() {
        getConfiguration().shutdown();
    }
}
