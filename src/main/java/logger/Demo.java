package logger;

import org.apache.log4j.Logger;

public class Demo {
	static Logger log = Logger.getLogger(Demo.class);

	public static void main(String[] args) {
		log.error("payment failed");
		log.info("info msg");
		log.warn("warining msg");
		log.trace("tracing msg");
		log.debug("debug msg");
	}
}
