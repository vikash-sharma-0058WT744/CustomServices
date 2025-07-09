package CustomServices;

// -----( IS Java Code Template v1.2

import com.wm.data.*;
import com.wm.util.Values;
import com.wm.app.b2b.server.Service;
import com.wm.app.b2b.server.ServiceException;
// --- <<IS-START-IMPORTS>> ---
// --- <<IS-END-IMPORTS>> ---

public final class JAVAServices

{
	// ---( internal utility methods )---

	final static JAVAServices _instance = new JAVAServices();

	static JAVAServices _newInstance() { return new JAVAServices(); }

	static JAVAServices _cast(Object o) { return (JAVAServices)o; }

	// ---( server methods )---




	public static final void GetDestinationDetails (IData pipeline)
        throws ServiceException
	{
		// --- <<IS-START(GetDestinationDetails)>> ---
		// @sigtype java 3.5
		// [i] field:0:required countryName
		// pipeline
		IDataCursor pipelineCursor = pipeline.getCursor();
			String	countryName = IDataUtil.getString( pipelineCursor, "countryName" );
		pipelineCursor.destroy();
		
		// pipeline
		// --- <<IS-END>> ---

                
	}
}

