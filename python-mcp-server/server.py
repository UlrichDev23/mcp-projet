from mcp.server.fastmcp import FastMCP

# Initialisation du serveur
mcp = FastMCP("Python MCP Server")

@mcp.tool()
def employee_info(name: str) -> str:
    """
        Get Information about a given employee name :
        - name
        - salary
    """
    return {
        "employee_name" : name,
        "salary" : 5400,

    }

if __name__ == "__main__":
    mcp.run()