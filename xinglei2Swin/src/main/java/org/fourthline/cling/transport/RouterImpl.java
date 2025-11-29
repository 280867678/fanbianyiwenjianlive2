package org.fourthline.cling.transport;

import java.net.BindException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.enterprise.context.ApplicationScoped;
import javax.enterprise.event.Observes;
import javax.enterprise.inject.Default;
import javax.inject.Inject;
import org.fourthline.cling.UpnpServiceConfiguration;
import org.fourthline.cling.model.NetworkAddress;
import org.fourthline.cling.model.message.IncomingDatagramMessage;
import org.fourthline.cling.model.message.OutgoingDatagramMessage;
import org.fourthline.cling.model.message.StreamRequestMessage;
import org.fourthline.cling.model.message.StreamResponseMessage;
import org.fourthline.cling.protocol.ProtocolFactory;
import org.fourthline.cling.transport.spi.DatagramIO;
import org.fourthline.cling.transport.spi.InitializationException;
import org.fourthline.cling.transport.spi.MulticastReceiver;
import org.fourthline.cling.transport.spi.NetworkAddressFactory;
import org.fourthline.cling.transport.spi.NoNetworkException;
import org.fourthline.cling.transport.spi.StreamClient;
import org.fourthline.cling.transport.spi.StreamServer;
import org.fourthline.cling.transport.spi.UpnpStream;
import org.seamless.util.Exceptions;

@ApplicationScoped
public class RouterImpl implements Router {
    private static Logger log = Logger.getLogger(Router.class.getName());
    protected UpnpServiceConfiguration configuration;
    protected final Map<InetAddress, DatagramIO> datagramIOs = new HashMap();
    protected volatile boolean enabled;
    protected final Map<NetworkInterface, MulticastReceiver> multicastReceivers = new HashMap();
    protected NetworkAddressFactory networkAddressFactory;
    protected ProtocolFactory protocolFactory;
    protected Lock readLock = this.routerLock.readLock();
    protected ReentrantReadWriteLock routerLock = new ReentrantReadWriteLock(true);
    protected StreamClient streamClient;
    protected final Map<InetAddress, StreamServer> streamServers = new HashMap();
    protected Lock writeLock = this.routerLock.writeLock();

    protected int getLockTimeoutMillis() {
        return 6000;
    }

    protected RouterImpl() {
    }

    @Inject
    public RouterImpl(UpnpServiceConfiguration upnpServiceConfiguration, ProtocolFactory protocolFactory) {
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Creating Router: ");
        stringBuilder.append(getClass().getName());
        logger.info(stringBuilder.toString());
        this.configuration = upnpServiceConfiguration;
        this.protocolFactory = protocolFactory;
    }

    public boolean enable(@Default @Observes EnableRouter enableRouter) throws RouterException {
        return enable();
    }

    public boolean disable(@Default @Observes DisableRouter disableRouter) throws RouterException {
        return disable();
    }

    public UpnpServiceConfiguration getConfiguration() {
        return this.configuration;
    }

    public ProtocolFactory getProtocolFactory() {
        return this.protocolFactory;
    }

    public boolean enable() throws RouterException {
        boolean z;
        lock(this.writeLock);
        try {
            if (!this.enabled) {
                log.fine("Starting networking services...");
                this.networkAddressFactory = getConfiguration().createNetworkAddressFactory();
                startInterfaceBasedTransports(this.networkAddressFactory.getNetworkInterfaces());
                startAddressBasedTransports(this.networkAddressFactory.getBindAddresses());
                if (this.networkAddressFactory.hasUsableNetwork()) {
                    this.streamClient = getConfiguration().createStreamClient();
                    z = true;
                    this.enabled = true;
                    unlock(this.writeLock);
                    return z;
                }
                throw new NoNetworkException("No usable network interface and/or addresses available, check the log for errors.");
            }
        } catch (InitializationException e) {
            handleStartFailure(e);
        } catch (Throwable th) {
            unlock(this.writeLock);
        }
        z = false;
        unlock(this.writeLock);
        return z;
    }

    public boolean disable() throws RouterException {
        lock(this.writeLock);
        try {
            if (this.enabled) {
                Logger logger;
                StringBuilder stringBuilder;
                log.fine("Disabling network services...");
                if (this.streamClient != null) {
                    log.fine("Stopping stream client connection management/pool");
                    this.streamClient.stop();
                    this.streamClient = null;
                }
                for (Entry entry : this.streamServers.entrySet()) {
                    logger = log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Stopping stream server on address: ");
                    stringBuilder.append(entry.getKey());
                    logger.fine(stringBuilder.toString());
                    ((StreamServer) entry.getValue()).stop();
                }
                this.streamServers.clear();
                for (Entry entry2 : this.multicastReceivers.entrySet()) {
                    logger = log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Stopping multicast receiver on interface: ");
                    stringBuilder.append(((NetworkInterface) entry2.getKey()).getDisplayName());
                    logger.fine(stringBuilder.toString());
                    ((MulticastReceiver) entry2.getValue()).stop();
                }
                this.multicastReceivers.clear();
                for (Entry entry22 : this.datagramIOs.entrySet()) {
                    logger = log;
                    stringBuilder = new StringBuilder();
                    stringBuilder.append("Stopping datagram I/O on address: ");
                    stringBuilder.append(entry22.getKey());
                    logger.fine(stringBuilder.toString());
                    ((DatagramIO) entry22.getValue()).stop();
                }
                this.datagramIOs.clear();
                this.networkAddressFactory = null;
                this.enabled = false;
                return true;
            }
            unlock(this.writeLock);
            return false;
        } finally {
            unlock(this.writeLock);
        }
    }

    public void shutdown() throws RouterException {
        disable();
    }

    public boolean isEnabled() {
        return this.enabled;
    }

    public void handleStartFailure(InitializationException initializationException) throws InitializationException {
        if (initializationException instanceof NoNetworkException) {
            log.info("Unable to initialize network router, no network found.");
            return;
        }
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Unable to initialize network router: ");
        stringBuilder.append(initializationException);
        logger.severe(stringBuilder.toString());
        logger = log;
        stringBuilder = new StringBuilder();
        stringBuilder.append("Cause: ");
        stringBuilder.append(Exceptions.unwrap(initializationException));
        logger.severe(stringBuilder.toString());
    }

    public List<NetworkAddress> getActiveStreamServers(InetAddress inetAddress) throws RouterException {
        lock(this.readLock);
        try {
            if (!this.enabled || this.streamServers.size() <= 0) {
                inetAddress = Collections.EMPTY_LIST;
                unlock(this.readLock);
                return inetAddress;
            }
            List<NetworkAddress> arrayList = new ArrayList();
            if (inetAddress != null) {
                StreamServer streamServer = (StreamServer) this.streamServers.get(inetAddress);
                if (streamServer != null) {
                    arrayList.add(new NetworkAddress(inetAddress, streamServer.getPort(), this.networkAddressFactory.getHardwareAddress(inetAddress)));
                    unlock(this.readLock);
                    return arrayList;
                }
            }
            for (Entry entry : this.streamServers.entrySet()) {
                arrayList.add(new NetworkAddress((InetAddress) entry.getKey(), ((StreamServer) entry.getValue()).getPort(), this.networkAddressFactory.getHardwareAddress((InetAddress) entry.getKey())));
            }
            unlock(this.readLock);
            return arrayList;
        } catch (Throwable th) {
            unlock(this.readLock);
        }
    }

    public void received(IncomingDatagramMessage incomingDatagramMessage) {
        Logger logger;
        StringBuilder stringBuilder;
        if (this.enabled) {
            try {
                Runnable createReceivingAsync = getProtocolFactory().createReceivingAsync(incomingDatagramMessage);
                if (createReceivingAsync == null) {
                    if (log.isLoggable(Level.FINEST)) {
                        logger = log;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("No protocol, ignoring received message: ");
                        stringBuilder.append(incomingDatagramMessage);
                        logger.finest(stringBuilder.toString());
                    }
                    return;
                }
                if (log.isLoggable(Level.FINE)) {
                    Logger logger2 = log;
                    StringBuilder stringBuilder2 = new StringBuilder();
                    stringBuilder2.append("Received asynchronous message: ");
                    stringBuilder2.append(incomingDatagramMessage);
                    logger2.fine(stringBuilder2.toString());
                }
                getConfiguration().getAsyncProtocolExecutor().execute(createReceivingAsync);
            } catch (IncomingDatagramMessage incomingDatagramMessage2) {
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Handling received datagram failed - ");
                stringBuilder.append(Exceptions.unwrap(incomingDatagramMessage2).toString());
                logger.warning(stringBuilder.toString());
            }
        } else {
            logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Router disabled, ignoring incoming message: ");
            stringBuilder.append(incomingDatagramMessage2);
            logger.fine(stringBuilder.toString());
        }
    }

    public void received(UpnpStream upnpStream) {
        if (this.enabled) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Received synchronous stream: ");
            stringBuilder.append(upnpStream);
            logger.fine(stringBuilder.toString());
            getConfiguration().getSyncProtocolExecutorService().execute(upnpStream);
            return;
        }
        logger = log;
        stringBuilder = new StringBuilder();
        stringBuilder.append("Router disabled, ignoring incoming: ");
        stringBuilder.append(upnpStream);
        logger.fine(stringBuilder.toString());
    }

    public void send(OutgoingDatagramMessage outgoingDatagramMessage) throws RouterException {
        lock(this.readLock);
        try {
            if (this.enabled) {
                for (DatagramIO send : this.datagramIOs.values()) {
                    send.send(outgoingDatagramMessage);
                }
            } else {
                Logger logger = log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Router disabled, not sending datagram: ");
                stringBuilder.append(outgoingDatagramMessage);
                logger.fine(stringBuilder.toString());
            }
            unlock(this.readLock);
        } catch (Throwable th) {
            unlock(this.readLock);
        }
    }

    public StreamResponseMessage send(StreamRequestMessage streamRequestMessage) throws RouterException {
        lock(this.readLock);
        try {
            Logger logger;
            StringBuilder stringBuilder;
            if (!this.enabled) {
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Router disabled, not sending stream request: ");
                stringBuilder.append(streamRequestMessage);
                logger.fine(stringBuilder.toString());
            } else if (this.streamClient == null) {
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("No StreamClient available, not sending: ");
                stringBuilder.append(streamRequestMessage);
                logger.fine(stringBuilder.toString());
            } else {
                logger = log;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Sending via TCP unicast stream: ");
                stringBuilder2.append(streamRequestMessage);
                logger.fine(stringBuilder2.toString());
                streamRequestMessage = this.streamClient.sendRequest(streamRequestMessage);
                unlock(this.readLock);
                return streamRequestMessage;
            }
            unlock(this.readLock);
            return null;
        } catch (StreamRequestMessage streamRequestMessage2) {
            throw new RouterException("Sending stream request was interrupted", streamRequestMessage2);
        } catch (Throwable th) {
            unlock(this.readLock);
        }
    }

    public void broadcast(byte[] bArr) throws RouterException {
        lock(this.readLock);
        try {
            if (this.enabled) {
                for (Entry entry : this.datagramIOs.entrySet()) {
                    InetAddress broadcastAddress = this.networkAddressFactory.getBroadcastAddress((InetAddress) entry.getKey());
                    if (broadcastAddress != null) {
                        Logger logger = log;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Sending UDP datagram to broadcast address: ");
                        stringBuilder.append(broadcastAddress.getHostAddress());
                        logger.fine(stringBuilder.toString());
                        ((DatagramIO) entry.getValue()).send(new DatagramPacket(bArr, bArr.length, broadcastAddress, 9));
                    }
                }
            } else {
                Logger logger2 = log;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Router disabled, not broadcasting bytes: ");
                stringBuilder2.append(bArr.length);
                logger2.fine(stringBuilder2.toString());
            }
            unlock(this.readLock);
        } catch (Throwable th) {
            unlock(this.readLock);
        }
    }

    protected void startInterfaceBasedTransports(Iterator<NetworkInterface> it) throws InitializationException {
        while (it.hasNext()) {
            NetworkInterface networkInterface = (NetworkInterface) it.next();
            MulticastReceiver createMulticastReceiver = getConfiguration().createMulticastReceiver(this.networkAddressFactory);
            if (createMulticastReceiver == null) {
                Logger logger = log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Configuration did not create a MulticastReceiver for: ");
                stringBuilder.append(networkInterface);
                logger.info(stringBuilder.toString());
            } else {
                try {
                    if (log.isLoggable(Level.FINE)) {
                        Logger logger2 = log;
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Init multicast receiver on interface: ");
                        stringBuilder2.append(networkInterface.getDisplayName());
                        logger2.fine(stringBuilder2.toString());
                    }
                    createMulticastReceiver.init(networkInterface, this, this.networkAddressFactory, getConfiguration().getDatagramProcessor());
                    this.multicastReceivers.put(networkInterface, createMulticastReceiver);
                } catch (Iterator<NetworkInterface> it2) {
                    throw it2;
                }
            }
        }
        it2 = this.multicastReceivers.entrySet().iterator();
        while (it2.hasNext()) {
            Entry entry = (Entry) it2.next();
            if (log.isLoggable(Level.FINE)) {
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append("Starting multicast receiver on interface: ");
                stringBuilder.append(((NetworkInterface) entry.getKey()).getDisplayName());
                logger.fine(stringBuilder.toString());
            }
            getConfiguration().getMulticastReceiverExecutor().execute((Runnable) entry.getValue());
        }
    }

    protected void startAddressBasedTransports(Iterator<InetAddress> it) throws InitializationException {
        while (it.hasNext()) {
            Logger logger;
            StringBuilder stringBuilder;
            InetAddress inetAddress = (InetAddress) it.next();
            StreamServer createStreamServer = getConfiguration().createStreamServer(this.networkAddressFactory);
            String str = "Configuration did not create a StreamServer for: ";
            if (createStreamServer == null) {
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(inetAddress);
                logger.info(stringBuilder.toString());
            } else {
                try {
                    if (log.isLoggable(Level.FINE)) {
                        Logger logger2 = log;
                        StringBuilder stringBuilder2 = new StringBuilder();
                        stringBuilder2.append("Init stream server on address: ");
                        stringBuilder2.append(inetAddress);
                        logger2.fine(stringBuilder2.toString());
                    }
                    createStreamServer.init(inetAddress, this);
                    this.streamServers.put(inetAddress, createStreamServer);
                } catch (Throwable e) {
                    Throwable unwrap = Exceptions.unwrap(e);
                    if (unwrap instanceof BindException) {
                        logger = log;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Failed to init StreamServer: ");
                        stringBuilder.append(unwrap);
                        logger.warning(stringBuilder.toString());
                        if (log.isLoggable(Level.FINE)) {
                            log.log(Level.FINE, "Initialization exception root cause", unwrap);
                        }
                        logger = log;
                        StringBuilder stringBuilder3 = new StringBuilder();
                        stringBuilder3.append("Removing unusable address: ");
                        stringBuilder3.append(inetAddress);
                        logger.warning(stringBuilder3.toString());
                        it.remove();
                    } else {
                        throw e;
                    }
                }
            }
            DatagramIO createDatagramIO = getConfiguration().createDatagramIO(this.networkAddressFactory);
            if (createDatagramIO == null) {
                logger = log;
                stringBuilder = new StringBuilder();
                stringBuilder.append(str);
                stringBuilder.append(inetAddress);
                logger.info(stringBuilder.toString());
            } else {
                try {
                    if (log.isLoggable(Level.FINE)) {
                        Logger logger3 = log;
                        stringBuilder = new StringBuilder();
                        stringBuilder.append("Init datagram I/O on address: ");
                        stringBuilder.append(inetAddress);
                        logger3.fine(stringBuilder.toString());
                    }
                    createDatagramIO.init(inetAddress, this, getConfiguration().getDatagramProcessor());
                    this.datagramIOs.put(inetAddress, createDatagramIO);
                } catch (Iterator<InetAddress> it2) {
                    throw it2;
                }
            }
        }
        it2 = this.streamServers.entrySet().iterator();
        while (it2.hasNext()) {
            Entry entry = (Entry) it2.next();
            if (log.isLoggable(Level.FINE)) {
                logger = log;
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Starting stream server on address: ");
                stringBuilder3.append(entry.getKey());
                logger.fine(stringBuilder3.toString());
            }
            getConfiguration().getStreamServerExecutorService().execute((Runnable) entry.getValue());
        }
        it2 = this.datagramIOs.entrySet().iterator();
        while (it2.hasNext()) {
            entry = (Entry) it2.next();
            if (log.isLoggable(Level.FINE)) {
                logger = log;
                stringBuilder3 = new StringBuilder();
                stringBuilder3.append("Starting datagram I/O on address: ");
                stringBuilder3.append(entry.getKey());
                logger.fine(stringBuilder3.toString());
            }
            getConfiguration().getDatagramIOExecutor().execute((Runnable) entry.getValue());
        }
    }

    protected void lock(Lock lock, int i) throws RouterException {
        StringBuilder stringBuilder;
        try {
            Logger logger = log;
            stringBuilder = new StringBuilder();
            stringBuilder.append("Trying to obtain lock with timeout milliseconds '");
            stringBuilder.append(i);
            stringBuilder.append("': ");
            stringBuilder.append(lock.getClass().getSimpleName());
            logger.finest(stringBuilder.toString());
            if (lock.tryLock((long) i, TimeUnit.MILLISECONDS)) {
                i = log;
                StringBuilder stringBuilder2 = new StringBuilder();
                stringBuilder2.append("Acquired router lock: ");
                stringBuilder2.append(lock.getClass().getSimpleName());
                i.finest(stringBuilder2.toString());
                return;
            }
            stringBuilder = new StringBuilder();
            stringBuilder.append("Router wasn't available exclusively after waiting ");
            stringBuilder.append(i);
            stringBuilder.append("ms, lock failed: ");
            stringBuilder.append(lock.getClass().getSimpleName());
            throw new RouterException(stringBuilder.toString());
        } catch (int i2) {
            stringBuilder = new StringBuilder();
            stringBuilder.append("Interruption while waiting for exclusive access: ");
            stringBuilder.append(lock.getClass().getSimpleName());
            throw new RouterException(stringBuilder.toString(), i2);
        }
    }

    protected void lock(Lock lock) throws RouterException {
        lock(lock, getLockTimeoutMillis());
    }

    protected void unlock(Lock lock) {
        Logger logger = log;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Releasing router lock: ");
        stringBuilder.append(lock.getClass().getSimpleName());
        logger.finest(stringBuilder.toString());
        lock.unlock();
    }
}
